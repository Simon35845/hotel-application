package com.grapefruitapps.hotelapp.dto;

import java.util.List;

public record HotelExtendedResponseDto(
        Long id,
        String name,
        String description,
        String brand,
        AddressDto address,
        ContactsDto contacts,
        ScheduleDto arrivalTime,
        List<String> amenities
){
}
