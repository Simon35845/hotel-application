package com.grapefruitapps.hotelapp.service;

import com.grapefruitapps.hotelapp.dto.AmenitiesDto;
import com.grapefruitapps.hotelapp.dto.HotelCreateRequestDto;
import com.grapefruitapps.hotelapp.dto.HotelResponseDto;
import com.grapefruitapps.hotelapp.dto.HotelExtendedResponseDto;
import com.grapefruitapps.hotelapp.entity.Amenity;
import com.grapefruitapps.hotelapp.entity.Hotel;
import com.grapefruitapps.hotelapp.mapper.AmenityMapper;
import com.grapefruitapps.hotelapp.mapper.HotelMapper;
import com.grapefruitapps.hotelapp.repository.HotelRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelService {
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;
    private final AmenityMapper amenityMapper;

    public List<HotelResponseDto> getHotels() {
        log.info("Get all hotels");
        List<Hotel> hotels = hotelRepository.findAll();
        log.info("Found {} hotels", hotels.size());
        return hotels.stream()
                .map(hotelMapper::mapToDto)
                .toList();
    }

    public HotelExtendedResponseDto getHotelById(Long id) {
        log.info("Finding hotel by id = {} ", id);
        Hotel hotel = hotelRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Not found hotel by id: " + id)
        );
        log.info("Found hotel with id = {}, name = {}", id, hotel.getName());
        return hotelMapper.mapToExtendedDto(hotel);
    }

    @Transactional
    public HotelResponseDto createHotel(HotelCreateRequestDto hotelDto) {
        log.info("Creating hotel with name = {} ", hotelDto.name());
        Hotel hotel = hotelMapper.mapToEntity(hotelDto);
        Hotel savedHotel = hotelRepository.save(hotel);
        log.info("Hotel was created, id = {}, name = {} ", savedHotel.getId(), savedHotel.getName());
        return hotelMapper.mapToDto(savedHotel);
    }

    @Transactional
    public void addAmenities(Long id, AmenitiesDto amenitiesDto){
        log.info("Adding {} amenities to hotel with id = {} ", amenitiesDto.amenities().size(), id);
        Hotel hotel = hotelRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Not found hotel by id: " + id)
        );
        List<Amenity> amenities = amenityMapper.mapToEntities(amenitiesDto.amenities());
        amenities.forEach(amenity -> amenity.setHotel(hotel));
        hotel.setAmenities(amenities);
        hotelRepository.save(hotel);
    }
}
