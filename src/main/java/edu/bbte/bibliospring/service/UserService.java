package edu.bbte.bibliospring.service;

import edu.bbte.bibliospring.model.User;

import java.util.List;

public interface UserService {
    User findById(Long id);

    List<User> findAll();

    void update(User entity);

    void delete(User entity);

    User findByUsername(String username);
}
