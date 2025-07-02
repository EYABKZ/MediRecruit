package tn.esprit.medianet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.medianet.Entity.Candidature;

public interface CandidatureRepository extends JpaRepository<Candidature, Long>

{
}
