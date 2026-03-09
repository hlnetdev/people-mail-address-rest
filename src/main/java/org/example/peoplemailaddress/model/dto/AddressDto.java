package org.example.peoplemailaddress.model.dto;

import jakarta.validation.constraints.Size;

public record AddressDto(
        @Size(max=5)
        String addrType,

        @Size(max=300)
        String addrInfo
) {}
