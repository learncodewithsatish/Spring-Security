package com.springsecurity.controller;

import com.springsecurity.model.entity.JwtResponse;
import com.springsecurity.model.entity.LoginRequest;
import com.springsecurity.model.entity.User;
import com.springsecurity.repository.UserRepository;
import com.springsecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/save")
    public User saveUser(@RequestBody User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @PostMapping("/jwt-token")
    public ResponseEntity<JwtResponse> generateJwtToken(@RequestBody LoginRequest loginRequest){
        JwtResponse response = userService.generateToken(loginRequest);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
