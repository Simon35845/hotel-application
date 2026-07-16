package com.grapefruitapps.hotelapp.controller;

import com.grapefruitapps.hotelapp.dto.*;
import com.grapefruitapps.hotelapp.service.HotelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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
            @RequestBody HotelCreateRequestDto hotelRequest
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
