package com.example.football_sales.reservation.controller;

import com.example.football_sales.field.entity.FootballField;
import com.example.football_sales.field.service.FootballFieldService;
import com.example.football_sales.reservation.dto.ReservationRequest;
import com.example.football_sales.reservation.dto.TimeSlotDto;
import com.example.football_sales.reservation.entity.Reservation;
import com.example.football_sales.reservation.service.AvailabilityService;
import com.example.football_sales.reservation.service.ReservationService;
import com.example.football_sales.user.entity.User;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;
    private final AvailabilityService availabilityService;
    private final FootballFieldService footballFieldService;

    @PostMapping
    public Reservation reserve(
            @Valid @RequestBody ReservationRequest request,
            Principal principal
    ) {
        User user = (User) ((org.springframework.security.core.Authentication) principal)
                .getPrincipal();

        return reservationService.createReservation(request, user);
    }

    @GetMapping("/my")
    public List<Reservation> myReservations(Principal principal) {
        User user = (User) ((org.springframework.security.core.Authentication) principal)
                .getPrincipal();

        return reservationService.getUserReservations(user);
    }

    @GetMapping("/available-slots/{fieldId}")
    public List<TimeSlotDto> availableSlots(
            @PathVariable Long fieldId,
            @RequestParam LocalDate date
    ) {
        FootballField field = footballFieldService.getById(fieldId);
        return availabilityService.getAvailableSlots(field, date);
    }
}
