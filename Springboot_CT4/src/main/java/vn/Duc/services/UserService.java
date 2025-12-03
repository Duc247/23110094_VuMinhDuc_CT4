package vn.Duc.services;

import java.util.List;
import java.util.Optional;

import vn.Duc.entity.User;

public interface UserService {

    User findByUsername(String username);

    User findByUsernameAndPassword(String username, String password);

    User findByUsernameAndEmail(String username, String email);

    boolean existsByUsername(String username);

    void save(User user);

    Optional<User> findById(Integer id);

    List<User> findAll();

    void deleteById(Integer id);

    List<User> searchByKeyword(String keyword);
}
