package com.example.football_sales.common.util;

import com.example.football_sales.reservation.dto.TimeSlotDto;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public final class TimeSlotUtil {

    private TimeSlotUtil() {
        // Utility class – prevent instantiation
    }

    public static List<TimeSlotDto> generateHourlySlots(
            LocalTime openTime,
            LocalTime closeTime
    ) {
        List<TimeSlotDto> slots = new ArrayList<>();

        LocalTime current = openTime;

        while (current.isBefore(closeTime)) {
            LocalTime next = current.plusHours(1);

            if (next.isAfter(closeTime)) {
                break;
            }

            slots.add(new TimeSlotDto(current, next));
            current = next;
        }

        return slots;
    }
}
