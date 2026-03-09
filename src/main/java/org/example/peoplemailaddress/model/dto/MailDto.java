package org.example.peoplemailaddress.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record MailDto(
        @Size(max = 5)
        String emailType,

        @Email(message = "Must be valid email address")
        @Size(max = 40)
        String email
) {}
