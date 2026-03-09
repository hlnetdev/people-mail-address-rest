package org.example.peoplemailaddress.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PersonDto(

        @NotBlank(message = "Full name cannot be empty")
        @Size(max = 90, message = "Full name must be at most 90 characters")
        @Pattern(regexp = "^[A-Za-zА-Яа-я\\s-]+$", message = "Invalid full name format")
        String fullName,

        @Pattern(regexp = "^\\d{10}$", message = "Pin must be exactly 10 digits when provided")
        String pin
) {
}
