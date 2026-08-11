package com.project.fitness.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.fitness.model.Users;

public interface UserRepository extends JpaRepository<Users, String> {

    Optional<Users> findByEmail(String email);
    
}
