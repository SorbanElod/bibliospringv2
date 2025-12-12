package edu.bbte.bibliospring.api;

import edu.bbte.bibliospring.api.mapper.UserMapper;
import edu.bbte.bibliospring.dto.in.UserInDto;
import edu.bbte.bibliospring.dto.out.UserOutDto;
import edu.bbte.bibliospring.model.User;
import edu.bbte.bibliospring.service.LoginService;
import edu.bbte.bibliospring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Collection;

@RestController
@RequestMapping(path = "/users")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private LoginService loginService;

    @GetMapping
    public Collection<UserOutDto> getUsers() {
        Collection<User> users = userService.findAll();
        return users.stream()
                .map(userMapper::userToUserOutDto)
                .toList();
   }

   @GetMapping("/{id}")
   public UserOutDto getUser(@PathVariable Long id) {
         return userMapper.userToUserOutDto(userService.findById(id));
   }

   @PostMapping
    public ResponseEntity<UserOutDto> createUser(@RequestBody UserInDto userInDto) {
        if(userInDto.getUsername().equals("admin")){
            throw new ApiException("Username not allowed");
        }
        UserOutDto createdUser = userMapper.userToUserOutDto(loginService.register(userMapper.userInDtoToUser(userInDto)));
        return  ResponseEntity.created(URI.create("/users/" + createdUser.getId())).body(createdUser);

    }
}