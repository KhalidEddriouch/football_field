package com.example.football_sales.field.repository;

import com.example.football_sales.field.entity.FootballField;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FootballFieldRepository extends JpaRepository<FootballField, Long> {
}
