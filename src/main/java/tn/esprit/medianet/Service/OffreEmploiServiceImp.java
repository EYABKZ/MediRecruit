package tn.esprit.medianet.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.medianet.Entity.OffreEmploi;
import tn.esprit.medianet.Repository.OffreEmploiRepository;

import java.util.List;
@Service
public class OffreEmploiServiceImp implements IOffreEmploiService {
    @Autowired
    private OffreEmploiRepository offreEmploiRepository;
    @Override
    public OffreEmploi addOffre(OffreEmploi offre) {
        return offreEmploiRepository.save(offre);
    }

    @Override
    public List<OffreEmploi> getAllOffres() {
        return offreEmploiRepository.findAll();
    }

    @Override
    public OffreEmploi getOffreById(Long idOffreEmploi) {
        return offreEmploiRepository.getReferenceById(idOffreEmploi);
    }

    @Override
    public OffreEmploi updateOffre(Long idOffreEmploi, OffreEmploi updatedOffre) {
        return offreEmploiRepository.getReferenceById(idOffreEmploi);
    }

    @Override
    public void deleteOffre(Long idOffreEmploi) {
        offreEmploiRepository.deleteById(idOffreEmploi);

    }
}
