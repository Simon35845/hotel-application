package com.grapefruitapps.hotelapp.repository;

import com.grapefruitapps.hotelapp.entity.Amenity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AmenityRepository extends JpaRepository<Amenity, Long> {
    @Modifying
    @Query(value = "INSERT INTO amenities (name, hotel_id) VALUES (:name, :hotelId)",
            nativeQuery = true)
    void insertAmenityByHotelId(@Param("name") String name, @Param("hotelId") Long hotelId);

    @Modifying
    @Query("DELETE FROM Amenity a WHERE a.hotel.id = :hotelId")
    void deleteAmenitiesByHotelId(@Param("hotelId") Long hotelId);
}
