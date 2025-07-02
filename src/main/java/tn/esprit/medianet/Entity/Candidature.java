package tn.esprit.medianet.Entity;

import jakarta.persistence.*;

import java.util.Date;
@Entity
public class Candidature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCandidature;

    @Enumerated(EnumType.STRING)
    private Statut statut;
    private Date dateSoumission;

    public Long getIdCandidature() {
        return idCandidature;
    }

    public void setIdCandidature(Long idCandidature) {
        this.idCandidature = idCandidature;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public Date getDateSoumission() {
        return dateSoumission;
    }

    public void setDateSoumission(Date dateSoumission) {
        this.dateSoumission = dateSoumission;
    }

    public Candidat getCandidat() {
        return candidat;
    }

    public void setCandidat(Candidat candidat) {
        this.candidat = candidat;
    }

    public OffreEmploi getOffre() {
        return offre;
    }

    public void setOffre(OffreEmploi offre) {
        this.offre = offre;
    }

    public ScoreMatching getScore() {
        return score;
    }

    public void setScore(ScoreMatching score) {
        this.score = score;
    }

    @ManyToOne
    private Candidat candidat;

    @ManyToOne
    private OffreEmploi offre;

    @OneToOne(cascade = CascadeType.ALL)
    private ScoreMatching score;
}

