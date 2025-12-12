package edu.bbte.bibliospring.api;

import edu.bbte.bibliospring.api.mapper.UserMapper;
import edu.bbte.bibliospring.dto.in.UserInDto;
import edu.bbte.bibliospring.service.LoginService;
import edu.bbte.bibliospring.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @Autowired
    private LoginService loginService;
    @Autowired
    private UserMapper userMapper;

    @PostMapping("/login")
    public Boolean login(@RequestBody @Valid UserInDto userInDto) {
        return loginService.login(userMapper.userInDtoToUser(userInDto));
    }

}
