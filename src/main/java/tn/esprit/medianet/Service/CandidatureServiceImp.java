package tn.esprit.medianet.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.medianet.Entity.Candidature;
import tn.esprit.medianet.Repository.CandidatureRepository;

import java.util.List;

@Service
public class CandidatureServiceImp implements ICandidatureService {

    @Autowired
    private CandidatureRepository candidatureRepository;

    @Override
    public Candidature addCandidature(Candidature candidature) {
        return candidatureRepository.save(candidature);
    }

    @Override
    public List<Candidature> getAllCandidatures() {
        return candidatureRepository.findAll();
    }

    @Override
    public Candidature getCandidatureById(Long idCandidature) {
        return candidatureRepository.findById(idCandidature).orElse(null);
    }

    @Override
    public Candidature updateCandidature(Long idCandidature, Candidature updatedCandidature) {
        if (candidatureRepository.existsById(idCandidature)) {
            updatedCandidature.setIdCandidature(idCandidature); // assure qu'on met à jour la bonne entité
            return candidatureRepository.save(updatedCandidature);
        }
        return null;
    }

    @Override
    public void deleteCandidature(Long idCandidature) {
        candidatureRepository.deleteById(idCandidature);
    }
}