package org.example.peoplemailaddress.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PersonResponseDto(

        Integer id,
        String fullName,
        String pin,
        List<MailDto> emails,
        List<AddressDto> addresses

) {
}
