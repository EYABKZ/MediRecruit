package tn.esprit.medianet.Service;

import tn.esprit.medianet.Entity.OffreEmploi;

import java.util.List;

public interface IOffreEmploiService
{
    OffreEmploi addOffre(OffreEmploi offre);
    List<OffreEmploi> getAllOffres();
    OffreEmploi getOffreById(Long idOffreEmploi);
    OffreEmploi updateOffre(Long idOffreEmploi, OffreEmploi updatedOffre);
    void deleteOffre(Long idOffreEmploi);
}
