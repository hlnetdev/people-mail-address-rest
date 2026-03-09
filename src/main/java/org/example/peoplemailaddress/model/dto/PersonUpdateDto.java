package org.example.peoplemailaddress.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PersonUpdateDto(
        Integer id,
        @Valid PersonDto personDto,
        List<@Valid MailDto> emails,
        List<@Valid AddressDto> addresses

) {
}
