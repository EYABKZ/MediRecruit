package tn.esprit.medianet.Service;

import tn.esprit.medianet.Entity.CV;

import java.util.List;

public interface ICVService
{
    CV addCv(CV cv);
    List<CV> getAllCvs();
    CV getCvById(Long idCV);
    CV updateCv(Long idCV, CV cv);
    void deleteCv(Long idCV);
}

