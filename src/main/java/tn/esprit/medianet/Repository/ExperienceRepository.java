package tn.esprit.medianet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.medianet.Entity.Experience;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
}
