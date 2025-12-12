package edu.bbte.bibliospring.service.impl;

import edu.bbte.bibliospring.model.User;
import edu.bbte.bibliospring.repository.UserRepository;
import edu.bbte.bibliospring.service.ServiceException;
import edu.bbte.bibliospring.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public List<User> findAll() {
        try {
            return userRepository.findAll();
        } catch (DataAccessException ex) {
            log.error("Error retrieving all users", ex);
            throw new ServiceException("Error retrieving all users", ex);
        }
    }

    @Override
    public void update(User entity) {
        userRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(User entity) {
        userRepository.delete(entity);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
