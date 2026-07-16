package com.grapefruitapps.hotelapp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "addresses", uniqueConstraints = {
        @UniqueConstraint(name = "unique_address",
                columnNames = {"country", "city", "street", "house_number"})
})
@NoArgsConstructor
@Getter
@Setter
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "house_number", nullable = false, length = 10)
    private String houseNumber;

    @Column(name = "street", nullable = false, length = 100)
    private String street;

    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @Column(name = "country", nullable = false, length = 100)
    private String country;

    @Column(name = "post_code", nullable = false, length = 10)
    private String postCode;

    @OneToOne(mappedBy = "address")
    private Hotel hotel;

    public Address(
            String houseNumber,
                   String street,
                   String city,
                   String country,
                   String postCode
    ) {
        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.country = country;
        this.postCode = postCode;
    }

    @Override
    public String toString() {
        return String.join(", ", houseNumber, street, city, postCode, country);
    }
}
