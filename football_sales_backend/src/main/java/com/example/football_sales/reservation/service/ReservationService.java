package com.example.football_sales.reservation.service;

import com.example.football_sales.common.exception.BusinessException;
import com.example.football_sales.field.entity.FootballField;
import com.example.football_sales.field.service.FootballFieldService;
import com.example.football_sales.reservation.dto.ReservationRequest;
import com.example.football_sales.reservation.entity.Reservation;
import com.example.football_sales.reservation.repository.ReservationRepository;
import com.example.football_sales.user.entity.User;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final FootballFieldService footballFieldService;

    public Reservation createReservation(
            ReservationRequest request,
            User user
    ) {
        FootballField field =
                footballFieldService.getById(request.getFootballFieldId());

        boolean exists =
                reservationRepository.existsByFootballFieldIdAndDateAndStartTimeAndEndTime(
                        field.getId(),
                        request.getDate(),
                        request.getStartTime(),
                        request.getEndTime()
                );

        if (exists) {
            throw new BusinessException("This time slot is already reserved");
        }

        Reservation reservation = Reservation.builder()
                .user(user)
                .footballField(field)
                .date(request.getDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getUserReservations(User user) {
        return reservationRepository.findByUserId(user.getId());
    }
}
