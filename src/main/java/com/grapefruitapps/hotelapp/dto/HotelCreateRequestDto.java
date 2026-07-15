package com.grapefruitapps.hotelapp.dto;

public record HotelCreateRequestDto(
        String name,
        String description,
        String brand,
        AddressDto address,
        ContactsDto contacts,
        ScheduleDto arrivalTime
) {
}
