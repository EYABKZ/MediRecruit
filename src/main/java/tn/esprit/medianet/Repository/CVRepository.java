package tn.esprit.medianet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.medianet.Entity.CV;

public interface CVRepository extends JpaRepository<CV, Long>
{
}
