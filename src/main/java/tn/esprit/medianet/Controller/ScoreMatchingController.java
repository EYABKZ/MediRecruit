package tn.esprit.medianet.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.medianet.Entity.ScoreMatching;
import tn.esprit.medianet.Service.IScoreService;

import java.util.List;

@RestController
@RequestMapping("/scores")
public class ScoreMatchingController {
    @Autowired
    private IScoreService scoreService;

    @GetMapping
    public List<ScoreMatching> getAllScores() {
        return scoreService.getAllScores();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScoreMatching> getScoreById(@PathVariable Long idScore) {
        ScoreMatching score = scoreService.getScoreById(idScore);
        return score != null ? ResponseEntity.ok(score) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ScoreMatching addScore(@RequestBody ScoreMatching score) {
        return scoreService.addScore(score);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScoreMatching> updateScore(@PathVariable Long idScore, @RequestBody ScoreMatching updated) {
        ScoreMatching result = scoreService.updateScore(idScore, updated);
        return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScore(@PathVariable Long idScore) {
        scoreService.deleteScore(idScore);
        return ResponseEntity.noContent().build();
    }

}
