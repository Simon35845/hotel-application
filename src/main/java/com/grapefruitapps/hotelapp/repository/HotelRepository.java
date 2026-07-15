package com.grapefruitapps.hotelapp.repository;

import com.grapefruitapps.hotelapp.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    @Query("""
            SELECT h FROM Hotel h
            LEFT JOIN FETCH h.address
            LEFT JOIN FETCH h.contacts
            """)
    List<Hotel> findAllHotelsWithAddressesAndContacts();

    @Query("""
            SELECT h FROM Hotel h
            LEFT JOIN FETCH h.address
            LEFT JOIN FETCH h.contacts
            LEFT JOIN FETCH h.schedule
            LEFT JOIN FETCH h.amenities
            WHERE h.id = :id
            """)
    Optional<Hotel> findHotelByIdWithAllData(@Param("id") Long id);
}
