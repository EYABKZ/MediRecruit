package tn.esprit.medianet.Service;

import tn.esprit.medianet.Entity.Experience;

import java.util.List;

public interface IExperienceService {
    Experience addExperience(Experience experience);
    List<Experience> getAllExperiences();
    Experience getExperienceById(Long idExperience);
    Experience updateExperience(Long idExperience, Experience experience);
    void deleteExperience(Long idExperience);
}
