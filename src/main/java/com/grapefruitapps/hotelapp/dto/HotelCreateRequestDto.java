package com.grapefruitapps.hotelapp.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record HotelCreateRequestDto(
        @NotBlank(message = "Hotel name is required")
        @Size(max = 100, message = "Hotel name cannot exceed 100 characters")
        String name,

        @Size(max = 1000, message = "Description cannot exceed 1000 characters")
        String description,

        @NotBlank(message = "Hotel name is required")
        @Size(max = 50, message = "Hotel brand cannot exceed 50 characters")
        String brand,

        @Valid
        @NotNull(message = "Address is required")
        AddressDto address,

        @Valid
        @NotNull(message = "Contacts is required")
        ContactsDto contacts,

        @Valid
        @NotNull(message = "Schedule is required")
        ScheduleDto arrivalTime
) {
}
