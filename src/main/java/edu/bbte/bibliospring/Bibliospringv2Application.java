package edu.bbte.bibliospring;

import edu.bbte.bibliospring.model.User;
import edu.bbte.bibliospring.service.LoginService;
import edu.bbte.bibliospring.service.UserService;
import jakarta.annotation.PostConstruct;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class Bibliospringv2Application {
    @Autowired
    private LoginService loginService;
    @Autowired
    private UserService userService;

    @PostConstruct
    private void postConstruct() {
        User firstUser = new User();
        firstUser.setUsername("Norbi");
        firstUser.setPassword("password1");

        User secondUser = new User();
        secondUser.setUsername("Levi");
        secondUser.setPassword("asd123");

//        loginService.register(firstUser);

//        loginService.register(secondUser);
        firstUser.setPassword("password1");
        log.info("First user login " + loginService.login(firstUser));
        log.info("Second user login" + loginService.login(secondUser));

        log.info("User with id 1L: " + userService.findById(1L));
        log.info("Find all users:" + userService.findAll());

    }

    public static void main(String[] args) {
        SpringApplication.run(Bibliospringv2Application.class, args);
    }
}
