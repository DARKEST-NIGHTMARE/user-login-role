package com.example.User.controller;

import com.example.User.entity.Users;
import com.example.User.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class AuthController {
 @Autowired
 private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Users user) {
        userService.registerUser(user);
        return new ResponseEntity<>("User registered need approval.", HttpStatus.CREATED);
    }


    @GetMapping("/users")
    public List<Users> findAll(){
        return userService.findAll();
    }
}

