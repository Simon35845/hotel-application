package com.grapefruitapps.hotelapp.mapper;

import com.grapefruitapps.hotelapp.dto.ScheduleDto;
import com.grapefruitapps.hotelapp.entity.Schedule;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Component
public class ScheduleMapper {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public Schedule mapToEntity(ScheduleDto scheduleDto) {
        LocalTime checkInTime = parseNullableString(scheduleDto.checkIn());
        LocalTime checkOutTime = parseNullableString(scheduleDto.checkOut());
        return new Schedule(checkInTime, checkOutTime);
    }

    public ScheduleDto mapToDto(Schedule schedule) {
        String checkIn = formatNullableTime(schedule.getCheckIn());
        String checkOut = formatNullableTime(schedule.getCheckOut());
        return new ScheduleDto(checkIn, checkOut);
    }

    private LocalTime parseNullableString(String timeString) {
        if (timeString != null && !timeString.isBlank()) {
            return LocalTime.parse(timeString, FORMATTER);
        } else {
            return null;
        }
    }

    private String formatNullableTime(LocalTime time){
        if (time != null) {
            return time.format(FORMATTER);
        } else {
            return null;
        }
    }
}
