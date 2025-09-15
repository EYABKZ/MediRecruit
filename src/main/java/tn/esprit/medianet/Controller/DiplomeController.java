package tn.esprit.medianet.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.medianet.Entity.Diplome;
import tn.esprit.medianet.Service.IDiplomeService;

import java.util.List;

@RestController
@RequestMapping("/diplomes")
public class DiplomeController {
    @Autowired
    private IDiplomeService diplomeService;

    @GetMapping
    public List<Diplome> getAllDiplomes() {
        return diplomeService.getAllDiplomes();
    }

    @GetMapping("/{idDiplome}")
    public ResponseEntity<Diplome> getDiplomeById(@PathVariable Long idDiplome) {
        Diplome diplome = diplomeService.getDiplomeById(idDiplome);
        return diplome != null ? ResponseEntity.ok(diplome) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Diplome addDiplome(@RequestBody Diplome diplome) {
        return diplomeService.addDiplome(diplome);
    }

    @PutMapping("/{idDiplome}")
    public ResponseEntity<Diplome> updateDiplome(@PathVariable Long idDiplome, @RequestBody Diplome updatedDiplome) {
        Diplome diplome = diplomeService.updateDiplome(idDiplome, updatedDiplome);
        return diplome != null ? ResponseEntity.ok(diplome) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idDiplome}")
    public ResponseEntity<Void> deleteDiplome(@PathVariable Long idDiplome) {
        diplomeService.deleteDiplome(idDiplome);
        return ResponseEntity.noContent().build();
    }
}
