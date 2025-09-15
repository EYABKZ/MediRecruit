package tn.esprit.medianet.Service;

import org.springframework.stereotype.Service;
import tn.esprit.medianet.Entity.User;

import java.util.List;

public interface IUserService
{  User addUser(User user);
    List<User> getAllUsers();
    User getUserById(Long idUser);
    User updateUser(Long idUser, User user);
    void deleteUser(Long idUser);


}
