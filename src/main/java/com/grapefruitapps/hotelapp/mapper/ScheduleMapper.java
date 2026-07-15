package com.grapefruitapps.hotelapp.mapper;

import com.grapefruitapps.hotelapp.dto.ScheduleDto;
import com.grapefruitapps.hotelapp.entity.Schedule;
import org.springframework.stereotype.Component;

@Component
public class ScheduleMapper implements Mapper<Schedule, ScheduleDto> {

    @Override
    public Schedule mapToEntity(ScheduleDto scheduleDto) {
        return new Schedule(scheduleDto.checkIn(), scheduleDto.checkOut());
    }

    @Override
    public ScheduleDto mapToDto(Schedule schedule) {
        return new ScheduleDto(schedule.getCheckIn(), schedule.getCheckOut());
    }
}
