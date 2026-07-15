package com.grapefruitapps.hotelapp.mapper;

import com.grapefruitapps.hotelapp.dto.AddressDto;
import com.grapefruitapps.hotelapp.entity.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper implements Mapper<Address, AddressDto> {

    @Override
    public Address mapToEntity(AddressDto addressDto) {
        return new Address(
                addressDto.houseNumber(),
                addressDto.street(),
                addressDto.city(),
                addressDto.country(),
                addressDto.postCode()
        );
    }

    @Override
    public AddressDto mapToDto(Address address) {
        return new AddressDto(
                address.getHouseNumber(),
                address.getStreet(),
                address.getCity(),
                address.getCountry(),
                address.getPostCode()
        );
    }
}
