package com.grapefruitapps.hotelapp.dto;

import java.util.List;

public record HotelExtendedDto (
        Long id,
        String name,
        String description,
        String brand,
        AddressDto address,
        ContactsDto contacts,
        ArrivalTimeDto arrivalTime,
        List<String> amenities
){
}
