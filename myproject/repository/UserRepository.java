package com.myproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.myproject.model.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
}
