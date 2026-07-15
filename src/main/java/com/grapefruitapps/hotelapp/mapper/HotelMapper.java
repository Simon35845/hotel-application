package com.grapefruitapps.hotelapp.mapper;

import com.grapefruitapps.hotelapp.dto.*;
import com.grapefruitapps.hotelapp.entity.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class HotelMapper {
    private final AddressMapper addressMapper;
    private final ContactsMapper contactsMapper;
    private final ScheduleMapper scheduleMapper;

    public HotelMapper(
            AddressMapper addressMapper,
            ContactsMapper contactsMapper,
            ScheduleMapper scheduleMapper
    ) {
        this.addressMapper = addressMapper;
        this.contactsMapper = contactsMapper;
        this.scheduleMapper = scheduleMapper;
    }

    public HotelResponseDto mapToDto(Hotel hotel){
        return new HotelResponseDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getAddress().toString(),
                hotel.getContacts().getPhone()
        );
    }

    public HotelExtendedResponseDto mapToExtendedDto(Hotel hotel){
        return new HotelExtendedResponseDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getBrand(),
                addressMapper.mapToDto(hotel.getAddress()),
                contactsMapper.mapToDto(hotel.getContacts()),
                scheduleMapper.mapToDto(hotel.getSchedule()),
                mapAmenitiesToStrings(hotel.getAmenities())
        );
    }

    public Hotel mapToEntity(HotelCreateRequestDto hotelDto){
        return new Hotel(
                hotelDto.name(),
                hotelDto.description(),
                hotelDto.brand(),
                addressMapper.mapToEntity(hotelDto.address()),
                contactsMapper.mapToEntity(hotelDto.contacts()),
                scheduleMapper.mapToEntity(hotelDto.arrivalTime())
        );
    }

    private List<String> mapAmenitiesToStrings(List<Amenity> amenities){
        return amenities.stream()
                .map(Amenity::getName)
                .toList();
    }
}
