package com.example.football_sales.reservation.repository;

import com.example.football_sales.reservation.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByFootballFieldIdAndDate(
            Long footballFieldId,
            LocalDate date
    );

    List<Reservation> findByUserId(Long userId);

    boolean existsByFootballFieldIdAndDateAndStartTimeAndEndTime(
            Long footballFieldId,
            LocalDate date,
            java.time.LocalTime startTime,
            java.time.LocalTime endTime
    );
}