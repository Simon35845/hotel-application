package com.grapefruitapps.hotelapp.dto;

import java.time.LocalTime;

public record ScheduleDto(
        LocalTime checkIn,
        LocalTime checkOut
){
}
