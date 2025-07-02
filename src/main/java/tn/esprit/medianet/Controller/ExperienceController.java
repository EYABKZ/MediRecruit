package tn.esprit.medianet.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.medianet.Entity.Experience;
import tn.esprit.medianet.Service.IExperienceService;

import java.util.List;

@RestController
@RequestMapping("/experiences")
public class ExperienceController {
    @Autowired
    private IExperienceService experienceService;

    @GetMapping
    public List<Experience> getAllExperiences() {
        return experienceService.getAllExperiences();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Experience> getExperienceById(@PathVariable Long idExperience) {
        Experience exp = experienceService.getExperienceById(idExperience);
        return exp != null ? ResponseEntity.ok(exp) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Experience addExperience(@RequestBody Experience experience) {
        return experienceService.addExperience(experience);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Experience> updateExperience(@PathVariable Long idExperience, @RequestBody Experience experience) {
        Experience updated = experienceService.updateExperience(idExperience, experience);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExperience(@PathVariable Long idExperience) {
        experienceService.deleteExperience(idExperience);
        return ResponseEntity.noContent().build();
    }
}
