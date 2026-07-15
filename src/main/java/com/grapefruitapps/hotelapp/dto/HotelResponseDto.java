package com.grapefruitapps.hotelapp.dto;

public record HotelResponseDto(
        Long id,
        String name,
        String description,
        String address,
        String phone
) {
}
