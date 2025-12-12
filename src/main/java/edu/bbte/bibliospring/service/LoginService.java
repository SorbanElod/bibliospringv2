package edu.bbte.bibliospring.service;

import edu.bbte.bibliospring.model.User;

public interface LoginService {
    Boolean login(User user);

    User register(User user);
}
