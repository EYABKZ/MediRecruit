package tn.esprit.medianet.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.medianet.Entity.Diplome;
import tn.esprit.medianet.Repository.DiplomeRepository;

import java.util.List;

@Service
public class DiplomeServiceImp implements IDiplomeService {
    @Autowired
    private DiplomeRepository diplomeRepository;

    @Override
    public Diplome addDiplome(Diplome diplome) {
        return diplomeRepository.save(diplome);
    }

    @Override
    public List<Diplome> getAllDiplomes() {
        return diplomeRepository.findAll();
    }

    @Override
    public Diplome getDiplomeById(Long idDiplome) {
        return diplomeRepository.findById(idDiplome).orElse(null);
    }
    @Override
    public Diplome updateDiplome(Long idDiplome, Diplome diplome) {
        return diplomeRepository.save(diplome);
    }

    @Override
    public void deleteDiplome(Long idDiplome) {
        diplomeRepository.deleteById(idDiplome);

    }
}
