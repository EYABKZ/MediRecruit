package tn.esprit.medianet.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.medianet.Entity.OffreEmploi;
import tn.esprit.medianet.Service.IOffreEmploiService;

import java.util.List;

@RestController
@RequestMapping("/offres")
public class OffreEmploiController
{  @Autowired
private IOffreEmploiService offreService;

    @GetMapping
    public List<OffreEmploi> getAll() {
        return offreService.getAllOffres();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OffreEmploi> getById(@PathVariable Long idOffreEmploi) {
        OffreEmploi offre = offreService.getOffreById(idOffreEmploi);
        return offre != null ? ResponseEntity.ok(offre) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public OffreEmploi create(@RequestBody OffreEmploi offre) {
        return offreService.addOffre(offre);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OffreEmploi> update(@PathVariable Long idOffreEmploi, @RequestBody OffreEmploi updated) {
        OffreEmploi offre = offreService.updateOffre(idOffreEmploi, updated);
        return ResponseEntity.ok(offre);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long idOffreEmploi) {
        offreService.deleteOffre(idOffreEmploi);
        return ResponseEntity.noContent().build();
    }
}
