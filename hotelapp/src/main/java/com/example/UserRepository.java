package com.example;

import com.example.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Додаткові методи (опціонально)
    User findByUsername(String username);

    User findByEmail(String email);
}