package com.grapefruitapps.hotelapp.mapper;

import com.grapefruitapps.hotelapp.entity.Amenity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AmenityMapper {
    public List<Amenity> mapToEntities(List<String> amenities){
        return amenities.stream()
                .map(Amenity::new)
                .toList();
    }

    public List<String> mapToStrings(List<Amenity> amenities){
        return amenities.stream()
                .map(Amenity::getName)
                .toList();
    }
}
