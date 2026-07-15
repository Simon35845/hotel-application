package com.grapefruitapps.hotelapp.service;

import com.grapefruitapps.hotelapp.dto.HotelCreateRequestDto;
import com.grapefruitapps.hotelapp.dto.HotelResponseDto;
import com.grapefruitapps.hotelapp.dto.HotelExtendedResponseDto;
import com.grapefruitapps.hotelapp.entity.Hotel;
import com.grapefruitapps.hotelapp.mapper.HotelMapper;
import com.grapefruitapps.hotelapp.repository.HotelRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class HotelService {
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    public HotelService(HotelRepository hotelRepository, HotelMapper hotelMapper) {
        this.hotelRepository = hotelRepository;
        this.hotelMapper = hotelMapper;
    }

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

    public HotelResponseDto createHotel(HotelCreateRequestDto hotelDto) {
        log.info("Creating hotel with name = {} ", hotelDto.name());
        Hotel hotel = hotelMapper.mapToEntity(hotelDto);
        Hotel savedHotel = hotelRepository.save(hotel);
        log.info("Hotel was created, id = {}, name = {} ", savedHotel.getId(), savedHotel.getName());
        return hotelMapper.mapToDto(savedHotel);
    }
}
