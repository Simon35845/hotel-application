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
            LEFT JOIN FETCH h.schedule
            ORDER BY h.id
            """)
    List<Hotel> getAllHotels();

    @Query("""
            SELECT h FROM Hotel h
            LEFT JOIN FETCH h.address
            LEFT JOIN FETCH h.contacts
            LEFT JOIN FETCH h.schedule
            LEFT JOIN FETCH h.amenities
            WHERE h.id = :id
            """)
    Optional<Hotel> getHotelByIdWithAllData(@Param("id") Long id);

    @Query("""
            SELECT DISTINCT h FROM Hotel h
            LEFT JOIN FETCH h.address ad
            LEFT JOIN FETCH h.contacts c
            LEFT JOIN FETCH h.schedule sc
            LEFT JOIN FETCH h.amenities am
            WHERE (:name IS NULL OR LOWER(h.name) = LOWER(:name))
            AND (:brand IS NULL OR LOWER(h.brand) = LOWER(:brand))
            AND (:city IS NULL OR LOWER(ad.city) = LOWER(:city))
            AND (:country IS NULL OR LOWER(ad.country) = LOWER(:country))
            AND (:amenity IS NULL OR LOWER(am.name) = LOWER(:amenity))
            ORDER BY h.id
            """)
    List<Hotel> getHotelsByFilter(
            @Param("name") String name,
            @Param("brand") String brand,
            @Param("city") String city,
            @Param("country") String country,
            @Param("amenity") String amenity
    );

    @Query("""
            SELECT h.brand, COUNT (h.id) FROM Hotel h
            GROUP BY h.brand
            ORDER BY h.brand
            """)
    List<Object[]> countHotelsByBrands();

    @Query("""
            SELECT ad.city, COUNT (h.id) FROM Hotel h
            INNER JOIN h.address ad
            GROUP BY ad.city
            ORDER BY ad.city
            """)
    List<Object[]> countHotelsByCities();

    @Query("""
            SELECT ad.country, COUNT (h.id) FROM Hotel h
            INNER JOIN h.address ad
            GROUP BY ad.country
            ORDER BY ad.country
            """)
    List<Object[]> countHotelsByCountries();

    @Query("""
            SELECT am.name, COUNT (h.id) FROM Hotel h
            INNER JOIN h.amenities am
            GROUP BY am.name
            ORDER BY am.name
            """)
    List<Object[]> countHotelsByAmenities();
}
