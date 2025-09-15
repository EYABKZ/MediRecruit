from fastapi import FastAPI
from pydantic import BaseModel
from typing import List, Optional, Dict, Any
import re, json, math
import numpy as np

# --- Optionnel: embeddings
try:
    from sentence_transformers import SentenceTransformer, util
    EMB_MODEL = SentenceTransformer("all-MiniLM-L6-v2")
except Exception:
    EMB_MODEL = None

app = FastAPI(title="Scoring IA", version="1.0.0")

class ScoreRequest(BaseModel):
    cv_text: str
    offer_text: str
    method: str = "TFIDF"  # BASIC | TFIDF | EMBEDDINGS
    top_k: int = 10

class ScoreResponse(BaseModel):
    score: float                 # 0..100
    method: str
    details: Dict[str, Any] = {} # explications (mots forts, etc.)

# -------- Utils --------
def normalize(s: str) -> str:
    return re.sub(r"[^a-z0-9+# ]+", " ", s.lower())

def tokenize(s: str) -> List[str]:
    s = normalize(s)
    toks = [t.strip() for t in s.split() if len(t.strip()) > 2]
    return toks

# -------- BASIC (intersection) --------
def basic_score(cv_text: str, offer_text: str, top_k=10):
    cv_tokens = set(tokenize(cv_text))
    offer_tokens = set(tokenize(offer_text))
    if not offer_tokens:
        return 0.0, {"note":"no offer tokens"}
    matches = len(cv_tokens.intersection(offer_tokens))
    # pondération naïve
    score = min(100.0, matches * 10.0)
    details = {
        "matches": matches,
        "matched_tokens": sorted(list(cv_tokens.intersection(offer_tokens)))[:top_k]
    }
    return score, details

# -------- TF-IDF + cosinus --------
def tfidf_cosine_score(cv_text: str, offer_text: str, top_k=10):
    cv_tokens = tokenize(cv_text)
    of_tokens = tokenize(offer_text)

    tf_cv = {}
    for t in cv_tokens: tf_cv[t] = tf_cv.get(t, 0) + 1
    tf_of = {}
    for t in of_tokens: tf_of[t] = tf_of.get(t, 0) + 1

    vocab = set(tf_cv) | set(tf_of)
    if not vocab:
        return 0.0, {"note":"empty vocab"}

    # idf sur corpus à 2 docs
    idf = {}
    for t in vocab:
        df = (1 if t in tf_cv else 0) + (1 if t in tf_of else 0)
        idf[t] = math.log((2.0 + 1) / (df + 1)) + 1.0

    def vec(tf):
        return {t: tf.get(t,0) * idf[t] for t in vocab}

    v_cv = vec(tf_cv)
    v_of = vec(tf_of)

    # cosinus
    def dot(a,b): return sum(a[t]*b[t] for t in vocab)
    def norm(a):  return math.sqrt(sum(x*x for x in a.values()))
    n1, n2 = norm(v_cv), norm(v_of)
    cosine = 0.0 if n1==0 or n2==0 else dot(v_cv, v_of)/(n1*n2)

    score = round(cosine * 100.0, 1)
    # top termes (poids TF-IDF de l’offre)
    top_offer = sorted([(t, v_of[t]) for t in vocab], key=lambda x: x[1], reverse=True)[:top_k]
    top_cv    = sorted([(t, v_cv[t]) for t in vocab], key=lambda x: x[1], reverse=True)[:top_k]
    details = {
        "cosine": cosine,
        "topOfferTerms": [t for t,_ in top_offer],
        "topCvTerms":    [t for t,_ in top_cv],
        "overlap":       sorted(list(set(tf_cv) & set(tf_of)))
    }
    return score, details

# -------- Embeddings (vraie sémantique) --------
def emb_score(cv_text: str, offer_text: str, top_k=10):
    if EMB_MODEL is None:
        return 0.0, {"error": "embeddings model not available"}
    emb_cv = EMB_MODEL.encode(cv_text, convert_to_tensor=True, normalize_embeddings=True)
    emb_of = EMB_MODEL.encode(offer_text, convert_to_tensor=True, normalize_embeddings=True)
    cosine = float(util.cos_sim(emb_cv, emb_of).cpu().numpy()[0][0])
    score = round(max(0.0, min(1.0, cosine)) * 100.0, 1)
    details = {"cosine": cosine}
    return score, details

@app.get("/health")
def health():
    return {"ok": True, "embeddings": EMB_MODEL is not None}

@app.post("/score", response_model=ScoreResponse)
def score(req: ScoreRequest):
    m = req.method.upper()
    if m == "BASIC":
        s, d = basic_score(req.cv_text, req.offer_text, req.top_k)
    elif m == "EMBEDDINGS":
        s, d = emb_score(req.cv_text, req.offer_text, req.top_k)
    else: # TFIDF par défaut
        s, d = tfidf_cosine_score(req.cv_text, req.offer_text, req.top_k)
    return ScoreResponse(score=s, method=m, details=d)
