package com.grapefruitapps.hotelapp.dto;

public record HotelDto(
        Long id,
        String name,
        String description,
        String address,
        String phone
) {
}
