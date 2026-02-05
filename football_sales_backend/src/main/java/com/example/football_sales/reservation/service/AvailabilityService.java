package com.example.football_sales.reservation.service;

import com.example.football_sales.common.util.TimeSlotUtil;
import com.example.football_sales.field.entity.FootballField;
import com.example.football_sales.reservation.dto.TimeSlotDto;
import com.example.football_sales.reservation.entity.Reservation;
import com.example.football_sales.reservation.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AvailabilityService {

    private final ReservationRepository reservationRepository;

    public List<TimeSlotDto> getAvailableSlots(
            FootballField field,
            LocalDate date
    ) {
        List<TimeSlotDto> allSlots =
                TimeSlotUtil.generateHourlySlots(
                        field.getOpenTime(),
                        field.getCloseTime()
                );

        List<Reservation> reservations =
                reservationRepository.findByFootballFieldIdAndDate(
                        field.getId(),
                        date
                );

        Set<String> reservedSlots = reservations.stream()
                .map(r -> r.getStartTime() + "-" + r.getEndTime())
                .collect(Collectors.toSet());

        return allSlots.stream()
                .filter(slot ->
                        !reservedSlots.contains(
                                slot.getStart() + "-" + slot.getEnd()
                        )
                )
                .toList();
    }
}
