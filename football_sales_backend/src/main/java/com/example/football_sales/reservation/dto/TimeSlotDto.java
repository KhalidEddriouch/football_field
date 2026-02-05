package com.example.football_sales.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalTime;

@Data
@AllArgsConstructor
public class TimeSlotDto {
    private LocalTime start;
    private LocalTime end;
}