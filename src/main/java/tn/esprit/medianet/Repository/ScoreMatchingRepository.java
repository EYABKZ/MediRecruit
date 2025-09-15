package tn.esprit.medianet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.medianet.Entity.ScoreMatching;

public interface ScoreMatchingRepository extends JpaRepository<ScoreMatching, Long> {
}
