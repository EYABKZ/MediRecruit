package tn.esprit.medianet.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.medianet.Entity.CV;
import tn.esprit.medianet.Service.ICVService;

import java.util.List;

@RestController
@RequestMapping("/cv")
public class CVController
{
    @Autowired
    private ICVService cvService;

    @GetMapping
    public List<CV> getAllCvs() {
        return cvService.getAllCvs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CV> getCvById(@PathVariable Long id) {
        CV cv = cvService.getCvById(id);
        return cv != null ? ResponseEntity.ok(cv) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public CV addCv(@RequestBody CV cv) {
        return cvService.addCv(cv);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CV> updateCv(@PathVariable Long id, @RequestBody CV updatedCv) {
        CV cv = cvService.updateCv(id, updatedCv);
        return cv != null ? ResponseEntity.ok(cv) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCv(@PathVariable Long id) {
        cvService.deleteCv(id);
        return ResponseEntity.noContent().build();
    }
}
