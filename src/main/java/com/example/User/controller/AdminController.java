package com.example.User.controller;

import com.example.User.entity.Users;
import com.example.User.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @GetMapping("/pending-approvals")
    public List<Users>getPendingUsers(){
        return UserService.getPendingUsers();
    }

//    @PostMapping("/approve/{userid}")
//    public Optional<ResponseEntity<String>> approveUser(@PathVariable Integer userid){
//        System.out.println("Users");
//        return userService.approveUser(userid)
//                .map(users ->
//                ResponseEntity.ok("User"+users.getName()));
//
//
//
//    }

    @PostMapping("/approve/{userid}")
    public ResponseEntity<String> approveUser(@PathVariable Integer userid) {
        System.out.println("Approving user with ID: " + userid);
        Optional<Users> userOptional = userService.approveUser(userid);
        if (userOptional.isPresent()) {
            Users approvedUser = userOptional.get();
            return ResponseEntity.ok("User " + approvedUser.getName() + " is approved.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User with ID " + userid + " not found.");
        }
    }



}
