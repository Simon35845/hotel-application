package com.grapefruitapps.hotelapp.mapper;

import com.grapefruitapps.hotelapp.dto.*;
import com.grapefruitapps.hotelapp.entity.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class HotelMapper {
    public HotelDto toHotelDto(Hotel hotel){
        return new HotelDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getAddress().toString(),
                hotel.getContacts().getPhone()
        );
    }

    public HotelExtendedDto toHotelExtendedDto(Hotel hotel){
        return new HotelExtendedDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getBrand(),
                toAddressDto(hotel.getAddress()),
                toContactsDto(hotel.getContacts()),
                toScheduleDto(hotel.getSchedule()),
                mapAmenitiesToStrings(hotel.getAmenities())
        );
    }

    private AddressDto toAddressDto(Address address){
        return new AddressDto(
                address.getHouseNumber(),
                address.getStreet(),
                address.getCity(),
                address.getCountry(),
                address.getPostCode()
        );
    }

    private ContactsDto toContactsDto(Contacts contacts){
        return new ContactsDto(
                contacts.getPhone(),
                contacts.getEmail()
        );
    }

    private ScheduleDto toScheduleDto(Schedule schedule){
        return new ScheduleDto(
                schedule.getCheckIn(),
                schedule.getCheckOut()
        );
    }

    private List<String> mapAmenitiesToStrings(List<Amenity> amenities){
        return amenities.stream()
                .map(Amenity::getName)
                .toList();
    }
}
