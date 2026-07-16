package com.grapefruitapps.hotelapp.controller;

import com.grapefruitapps.hotelapp.dto.*;
import com.grapefruitapps.hotelapp.service.HotelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@RequiredArgsConstructor
@Validated
public class HotelController {
    private final HotelService hotelService;

    @GetMapping("/hotels")
    public ResponseEntity<List<HotelResponseDto>> getAllHotels() {
        List<HotelResponseDto> hotels = hotelService.getAllHotels();
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/hotels/{id}")
    public ResponseEntity<HotelExtendedResponseDto> getHotelById(
            @PathVariable Long id
    ) {
        HotelExtendedResponseDto hotel = hotelService.getHotelById(id);
        return ResponseEntity.ok(hotel);
    }

    @GetMapping("/search")
    public ResponseEntity<List<HotelResponseDto>> getHotelsByFilter(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String amenity
    ) {
        List<HotelResponseDto> hotels = hotelService.getHotelsByFilter(name, brand, city, country, amenity);
        return ResponseEntity.ok(hotels);
    }

    @PostMapping("/hotels")
    public ResponseEntity<HotelResponseDto> createHotel(
            @RequestBody @Valid HotelCreateRequestDto hotelRequest
    ) {
        HotelResponseDto hotelResponse = hotelService.createHotel(hotelRequest);
        return ResponseEntity.ok(hotelResponse);
    }

    @PostMapping("/hotels/{id}/amenities")
    public ResponseEntity<Void> addAmenities(
            @PathVariable Long id,
            @RequestBody List<String> amenities
    ) {
        hotelService.addAmenities(id, amenities);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/histogram/{param}")
    public ResponseEntity<Map<String, Long>> getHotelById(
            @PathVariable String param
    ) {
        Map<String, Long> histogram = hotelService.getHistogramByParam(param);
        return ResponseEntity.ok(histogram);
    }
}
