package com.grapefruitapps.hotelapp.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hotels")
@NoArgsConstructor
@Getter
@Setter
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "description", length = 1000)
    private String description;

    @Column(name = "brand", nullable = false, length = 50)
    private String brand;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "contacts_id")
    private Contacts contacts;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "schedule_id")
    private Schedule schedule;

    @Setter(AccessLevel.NONE)
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "hotel")
    private List<Amenity> amenities = new ArrayList<>();

    public Hotel(
            String name,
                 String description,
                 String brand,
                 Address address,
                 Contacts contacts,
                 Schedule schedule
    ) {
        this.name = name;
        this.description = description;
        this.brand = brand;
        this.address = address;
        this.contacts = contacts;
        this.schedule = schedule;
    }

    public void addAmenities(List<Amenity> newAmenities){
        newAmenities.forEach(this::addAmenity);
    }

    private void addAmenity(Amenity amenity){
        amenities.add(amenity);
        amenity.setHotel(this);
    }
}
