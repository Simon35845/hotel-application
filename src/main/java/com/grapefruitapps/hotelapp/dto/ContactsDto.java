package com.grapefruitapps.hotelapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ContactsDto(
        @NotBlank(message = "Phone is required")
        @Size(max = 20, message = "Phone must cannot exceed 20 characters")
        String phone,

        @NotBlank(message = "Email is required")
        @Size(max = 100, message = "Email must cannot exceed 100 characters")
        String email
) {
}
