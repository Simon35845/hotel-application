package com.grapefruitapps.hotelapp.mapper;

import com.grapefruitapps.hotelapp.dto.*;
import com.grapefruitapps.hotelapp.entity.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class HotelMapper {
    private final AddressMapper addressMapper;
    private final ContactsMapper contactsMapper;
    private final ScheduleMapper scheduleMapper;

    public Hotel mapToEntity(HotelCreateRequestDto hotelDto) {
        Hotel hotel = new Hotel(
                hotelDto.name(),
                hotelDto.description(),
                hotelDto.brand(),
                addressMapper.mapToEntity(hotelDto.address()),
                contactsMapper.mapToEntity(hotelDto.contacts()),
                scheduleMapper.mapToEntity(hotelDto.arrivalTime())
        );
        hotel.getAddress().setHotel(hotel);
        hotel.getContacts().setHotel(hotel);
        hotel.getSchedule().setHotel(hotel);
        return hotel;
    }

    public HotelResponseDto mapToDto(Hotel hotel) {
        return new HotelResponseDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getAddress().toString(),
                hotel.getContacts().getPhone()
        );
    }

    public HotelExtendedResponseDto mapToExtendedDto(Hotel hotel) {
        return new HotelExtendedResponseDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getBrand(),
                addressMapper.mapToDto(hotel.getAddress()),
                contactsMapper.mapToDto(hotel.getContacts()),
                scheduleMapper.mapToDto(hotel.getSchedule()),
                hotel.getAmenities().stream()
                        .map(Amenity::getName)
                        .toList()
        );
    }

    public List<HotelResponseDto> mapToDtoList(List<Hotel> hotels) {
        return hotels.stream()
                .map(this::mapToDto)
                .toList();
    }
}
