package org.example.peoplemailaddress.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.peoplemailaddress.model.dto.PersonCreateDto;
import org.example.peoplemailaddress.model.dto.PersonResponseDto;
import org.example.peoplemailaddress.model.dto.PersonUpdateDto;
import org.example.peoplemailaddress.service.PeopleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/people")
@RequiredArgsConstructor
public class PeopleRestController {
    private final PeopleService peopleService;

    @GetMapping("/search")
    public List<PersonResponseDto> searchByName(@RequestParam("name") String name) {
        return peopleService.findByFullName(name == null ? "" : name.trim());
    }

    @GetMapping("/{id}")
    public PersonResponseDto getById(@PathVariable Integer id) {
        return peopleService.getPerson(id);
    }

    @PostMapping
    public ResponseEntity<PersonResponseDto> create(@Valid @RequestBody PersonCreateDto personCreateDto) {
        PersonResponseDto created = peopleService.createPerson(personCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @Valid @RequestBody PersonUpdateDto personUpdateDto) {
        PersonResponseDto updated = peopleService.updatePerson(id, personUpdateDto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        peopleService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }
}
