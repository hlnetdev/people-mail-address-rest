package org.example.peoplemailaddress.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PersonCreateDto(

        @NotNull @Valid
        PersonDto personDto,
        @NotNull @Size (min = 1)
        List<@Valid MailDto> emails,
        @NotNull @Size (min = 1)
        List<@Valid AddressDto> addresses

) {
}
