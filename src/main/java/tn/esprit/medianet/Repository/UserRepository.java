package tn.esprit.medianet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.medianet.Entity.User;

public interface UserRepository  extends JpaRepository<User, Long> {
    User findByEmail(String email);

    void deleteById(Long idUser);
}
