package tn.esprit.medianet.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.medianet.Entity.Candidature;
import tn.esprit.medianet.Service.ICandidatureService;

import java.util.List;
@RestController
@RequestMapping("/candidatures")

public class CandidatureController
{

    @Autowired
    private ICandidatureService candidatureService;

    @GetMapping
    public List<Candidature> getAllCandidatures() {
        return candidatureService.getAllCandidatures();
    }

    @GetMapping("/{idCandidature}")
    public ResponseEntity<Candidature> getCandidatureById(@PathVariable Long idCandidature) {
        Candidature candidature = candidatureService.getCandidatureById(idCandidature);
        return candidature != null ? ResponseEntity.ok(candidature) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Candidature addCandidature(@RequestBody Candidature candidature) {
        return candidatureService.addCandidature(candidature);
    }

    @PutMapping("/{idCandidature}")
    public ResponseEntity<Candidature> updateCandidature(@PathVariable Long idCandidature, @RequestBody Candidature updatedCandidature) {
        Candidature updated = candidatureService.updateCandidature(idCandidature, updatedCandidature);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idCandidature}")
    public ResponseEntity<Void> deleteCandidature(@PathVariable Long idCandidature) {
        candidatureService.deleteCandidature(idCandidature);
        return ResponseEntity.noContent().build();
    }
}

