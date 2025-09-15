package tn.esprit.medianet.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.medianet.Entity.ScoreMatching;
import tn.esprit.medianet.Repository.ScoreMatchingRepository;

import java.util.List;

@Service
public class ScoreServiceImp implements IScoreService {
    @Autowired
    private ScoreMatchingRepository scoreMatchingRepository;

    @Override
    public List<ScoreMatching> getAllScores() {
        return scoreMatchingRepository.findAll();
    }

    @Override
    public ScoreMatching getScoreById(Long idScore) {
        return scoreMatchingRepository.findById(idScore).get();
    }

    @Override
    public ScoreMatching addScore(ScoreMatching score) {
        return scoreMatchingRepository.save(score);
    }

    @Override
    public ScoreMatching updateScore(Long idScore, ScoreMatching updatedScore) {
        return scoreMatchingRepository.save(updatedScore);
    }

    @Override
    public void deleteScore(Long idScore)
    { scoreMatchingRepository.deleteById(idScore); }

    }

