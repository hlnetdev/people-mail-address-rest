package org.example.peoplemailaddress.mapper;

import org.example.peoplemailaddress.model.dto.PersonCreateDto;
import org.example.peoplemailaddress.model.dto.PersonDto;
import org.example.peoplemailaddress.model.entity.Person;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PersonMapper {
    PersonDto toDto(Person person);
    Person toEntity(PersonDto dto);
    Person toEntity(PersonCreateDto dto);
    void updatePersonFromDto(PersonDto dto, @MappingTarget Person person);
}
