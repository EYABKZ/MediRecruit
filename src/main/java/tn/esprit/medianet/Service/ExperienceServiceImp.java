package tn.esprit.medianet.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.medianet.Entity.Experience;
import tn.esprit.medianet.Repository.ExperienceRepository;

import java.util.List;
@Service
public class ExperienceServiceImp implements IExperienceService {
    @Autowired
    private ExperienceRepository experienceRepository;

    @Override
    public Experience addExperience(Experience experience) {
        return experienceRepository.save(experience);
    }

    @Override
    public List<Experience> getAllExperiences() {
        return experienceRepository.findAll();
    }

    @Override
    public Experience getExperienceById(Long idExperience) {
        return experienceRepository.findById(idExperience).get();
    }

    @Override
    public Experience updateExperience(Long idExperience, Experience experience) {
        return experienceRepository.save(experience);
    }

    @Override
    public void deleteExperience(Long idExperience)
    {  experienceRepository.deleteById(idExperience);

    }
}
