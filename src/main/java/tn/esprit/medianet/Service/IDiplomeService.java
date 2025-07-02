package tn.esprit.medianet.Service;

import tn.esprit.medianet.Entity.Diplome;

import java.util.List;

public interface IDiplomeService {
    Diplome addDiplome(Diplome diplome);
    List<Diplome> getAllDiplomes();
    Diplome getDiplomeById(Long idDiplome);
    Diplome updateDiplome(Long idDiplome, Diplome diplome);
    void deleteDiplome(Long idDiplome);
}
