package org.example.peoplemailaddress.service;

import org.example.peoplemailaddress.model.dto.PersonCreateDto;
import org.example.peoplemailaddress.model.dto.PersonResponseDto;
import org.example.peoplemailaddress.model.dto.PersonUpdateDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PeopleService {
    PersonResponseDto getPerson(Integer id);
    List<PersonResponseDto> findByFullName(String name);
    PersonResponseDto createPerson(PersonCreateDto personCreateDto);
    PersonResponseDto updatePerson(Integer id, PersonUpdateDto personUpdateDto);
    void deletePerson(Integer id);
}
