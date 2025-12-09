package com.example.User.service;

import com.example.User.DAO.UserRepo;
import com.example.User.entity.Users;
import com.example.User.exception.EmailExists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.util.List;

@Service
public class UserService {
    private static UserRepo userRepo;

    @Autowired
    public UserService (UserRepo ur){
        userRepo=ur;
    }

    public Users registerUser(Users user) {
        if (userRepo.existsByEmail(user.getEmail())){
            throw new EmailExists("an account with same email already exists");
        }
        user.setPassword("{noop}" + user.getPassword());
        user.setRole("ROLE_USER");
        user.setEnabled(false);
        return userRepo.save(user);
    }

    public static List<Users> getPendingUsers() {
        return userRepo.findByEnabledFalse();
    }


    public Optional<Users> approveUser(int userId) {
        Optional<Users> userOptional = userRepo.findById(userId);
        if (userOptional.isPresent()) {
            Users user = userOptional.get();
            user.setEnabled(true);
            userRepo.save(user);
        }
        System.out.println(userOptional);
        return userOptional;
    }

    public List<Users> findAll(){
        return userRepo.findAll();
    }
    public Users save(Users user){
        return userRepo.save(user);
    }
}
