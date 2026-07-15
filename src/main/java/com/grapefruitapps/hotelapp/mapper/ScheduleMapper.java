package com.grapefruitapps.hotelapp.mapper;

import com.grapefruitapps.hotelapp.dto.ScheduleDto;
import com.grapefruitapps.hotelapp.entity.Schedule;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Component
public class ScheduleMapper implements Mapper<Schedule, ScheduleDto> {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public Schedule mapToEntity(ScheduleDto scheduleDto) {
        return new Schedule(
                LocalTime.parse(scheduleDto.checkIn(), FORMATTER),
                LocalTime.parse(scheduleDto.checkOut(), FORMATTER)
        );
    }

    @Override
    public ScheduleDto mapToDto(Schedule schedule) {
        return new ScheduleDto(
                schedule.getCheckIn().format(FORMATTER),
                schedule.getCheckOut().format(FORMATTER)
        );
    }
}
