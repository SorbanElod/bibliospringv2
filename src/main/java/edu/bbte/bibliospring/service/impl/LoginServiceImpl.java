package edu.bbte.bibliospring.service.impl;

import edu.bbte.bibliospring.model.User;
import edu.bbte.bibliospring.repository.UserRepository;
import edu.bbte.bibliospring.service.LoginService;
import edu.bbte.bibliospring.service.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Boolean login(User user) {
        User existingUser = userRepository.findByUsername(user.getUsername());
        return existingUser != null && passwordEncoder.matches(user.getPassword(), existingUser.getPassword());
    }

    @Override
    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        try {
            return userRepository.saveAndFlush(user);
        } catch (DataAccessException ex){
            log.error(ex.getMessage(), ex);
            throw new ServiceException("Registration failed", ex);
        }
    }
}
