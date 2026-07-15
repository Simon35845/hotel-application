package com.grapefruitapps.hotelapp.controller;

import com.grapefruitapps.hotelapp.dto.AmenitiesDto;
import com.grapefruitapps.hotelapp.dto.HotelCreateRequestDto;
import com.grapefruitapps.hotelapp.dto.HotelExtendedResponseDto;
import com.grapefruitapps.hotelapp.dto.HotelResponseDto;
import com.grapefruitapps.hotelapp.service.HotelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/property-view")
public class HotelController {
    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("/hotels")
    public ResponseEntity<List<HotelResponseDto>> getHotels() {
        List<HotelResponseDto> hotels = hotelService.getHotels();
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/hotels/{id}")
    public ResponseEntity<HotelExtendedResponseDto> getHotelById(
            @PathVariable Long id
    ) {
        HotelExtendedResponseDto hotel = hotelService.getHotelById(id);
        return ResponseEntity.ok(hotel);
    }

    @PostMapping("/hotels")
    public ResponseEntity<HotelResponseDto> createHotel(
            @RequestBody HotelCreateRequestDto hotelDto
            ) {
        HotelResponseDto hotel = hotelService.createHotel(hotelDto);
        return ResponseEntity.ok(hotel);
    }

    @PostMapping("/hotels/{id}/amenities")
    public ResponseEntity<Void> addAmenities(
            @PathVariable Long id,
            @RequestBody AmenitiesDto amenitiesDto
    ) {
        hotelService.addAmenities(id, amenitiesDto);
        return ResponseEntity.ok().build();
    }
}
