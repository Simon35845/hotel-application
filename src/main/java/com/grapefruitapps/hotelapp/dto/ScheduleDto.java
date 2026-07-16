package com.grapefruitapps.hotelapp.dto;

import jakarta.validation.constraints.NotBlank;

public record ScheduleDto(
        @NotBlank(message = "Check in time is required")
        String checkIn,

        String checkOut
){
}
