package com.grapefruitapps.hotelapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddressDto(
        @NotBlank(message = "House number is required")
        @Size(max = 10, message = "House number cannot exceed 10 characters")
        String houseNumber,

        @NotBlank(message = "Street is required")
        @Size(max = 100, message = "Street cannot exceed 100 characters")
        String street,

        @NotBlank(message = "City is required")
        @Size(max = 100, message = "City cannot exceed 100 characters")
        String city,

        @NotBlank(message = "Country is required")
        @Size(max = 100, message = "Country cannot exceed 100 characters")
        String country,

        @NotBlank(message = "Post code is required")
        @Size(max = 10, message = "Post code cannot exceed 10 characters")
        String postCode
) {
}
