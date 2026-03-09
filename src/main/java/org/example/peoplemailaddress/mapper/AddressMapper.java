package org.example.peoplemailaddress.mapper;

import org.example.peoplemailaddress.model.dto.AddressDto;
import org.example.peoplemailaddress.model.entity.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    @Mapping(target = "addrType", source = "addrType")
    @Mapping(target = "addrInfo", source = "addrInfo")
    AddressDto addressToAddressDto(Address address);

    @Mapping(target = "addrType", source = "addrType")
    @Mapping(target = "addrInfo", source = "addrInfo")
    Address addressDtoToAddress(AddressDto dto);

    List<AddressDto> addressesToDtoList(List<Address> addresses);
    List<Address> dtoToAddressList(List<AddressDto> dtos);
}
