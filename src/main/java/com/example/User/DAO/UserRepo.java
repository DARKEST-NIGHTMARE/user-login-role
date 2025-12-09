package com.example.User.DAO;
import com.example.User.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<Users,Integer> {

    Optional<Users> findByEmail(String username);
    List<Users>findByEnabledFalse();

    public List<Users>findAll();
    boolean existsByEmail(String email);
}
