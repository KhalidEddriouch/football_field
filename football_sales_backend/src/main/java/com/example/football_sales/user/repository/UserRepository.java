package com.example.football_sales.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.football_sales.user.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByCin(String cin);
}