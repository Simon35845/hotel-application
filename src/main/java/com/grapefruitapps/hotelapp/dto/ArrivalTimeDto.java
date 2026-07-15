package com.grapefruitapps.hotelapp.dto;

import java.time.LocalTime;

public record ArrivalTimeDto (
        LocalTime checkIn,
        LocalTime checkOut
){
}
