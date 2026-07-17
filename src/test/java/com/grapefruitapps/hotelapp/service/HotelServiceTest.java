package com.grapefruitapps.hotelapp.service;

import com.grapefruitapps.hotelapp.mapper.HotelMapper;
import com.grapefruitapps.hotelapp.repository.AmenityRepository;
import com.grapefruitapps.hotelapp.repository.HotelRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    private static final int MAX_LENGTH_OF_AMENITY_NAME = 100;

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private AmenityRepository amenityRepository;

    @Mock
    private HotelMapper hotelMapper;

    @InjectMocks
    public HotelService hotelService;

    @Test
    void addAmenities_amenityNameTooLong() {
        Long hotelId = 3L;

        List<String> amenitiesWithLongAmenityName = List.of(
                "amenity_1",
                "amenity_2",
                "amenity_3",
                "123456789_123456789_123456789_123456789_123456789_123456789_123456789_123456789_123456789_123456789_123"
        );

        when(hotelRepository.existsById(hotelId)).thenReturn(true);

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> hotelService.addAmenities(hotelId, amenitiesWithLongAmenityName));

        assertEquals(String.format("Amenity name cannot exceed %d characters ", MAX_LENGTH_OF_AMENITY_NAME),
                exception.getMessage());
        verify(hotelRepository).existsById(hotelId);
    }

    @Test
    void getHistogramByParam_IllegalParam() {
        String param = "Illegal_Param";

        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> hotelService.getHistogramByParam(param));

        assertEquals("Invalid histogram parameter", exception.getMessage());
    }

    @Test
    void getHistogramByParam_CityParam() {
        String param = "city";

        List<Object[]> results = List.of(
                new Object[]{"Brest", 2L},
                new Object[]{"Minsk", 4L}
        );

        when(hotelRepository.countHotelsByCities()).thenReturn(results);

        Map<String, Long> expectedHistogram = Map.of(
                "Brest", 2L,
                "Minsk", 4L
        );

        assertEquals(expectedHistogram, hotelService.getHistogramByParam(param));
    }
}