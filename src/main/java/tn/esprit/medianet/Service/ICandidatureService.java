package tn.esprit.medianet.Service;

import tn.esprit.medianet.Entity.Candidature;

import java.util.List;

public interface ICandidatureService {
    Candidature addCandidature(Candidature candidature);
    List<Candidature> getAllCandidatures();
    Candidature getCandidatureById(Long idCandidature);
    Candidature updateCandidature(Long idCandidature, Candidature candidature);
    void deleteCandidature(Long idCandidature);
}