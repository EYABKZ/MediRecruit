package tn.esprit.medianet.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.medianet.Entity.CV;
import tn.esprit.medianet.Repository.CVRepository;
import tn.esprit.medianet.Repository.CandidatureRepository;

import java.util.List;

@Service


public class CVServiceImp implements ICVService {
    @Autowired
    private CVRepository cvRepository;
    @Override
    public CV addCv(CV cv) {
        return cvRepository.save(cv) ;
    }

    @Override
    public List<CV> getAllCvs() {
        return List.of();
    }

    @Override
    public CV getCvById(Long idCV) {
        return cvRepository.getReferenceById(idCV);
    }

    @Override
    public CV updateCv(Long idCV, CV cv) {
        return cvRepository.save(cv);
    }

    @Override
    public void deleteCv(Long idCV) {
        cvRepository.deleteById(idCV);

    }
}
