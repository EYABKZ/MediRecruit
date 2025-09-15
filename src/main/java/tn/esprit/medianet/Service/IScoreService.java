package tn.esprit.medianet.Service;

import tn.esprit.medianet.Entity.ScoreMatching;

import java.util.List;

public interface IScoreService
{  List<ScoreMatching> getAllScores();
    ScoreMatching getScoreById(Long idScore);
    ScoreMatching addScore(ScoreMatching score);
    ScoreMatching updateScore(Long idScore, ScoreMatching updatedScore);
    void deleteScore(Long idScore);
}
