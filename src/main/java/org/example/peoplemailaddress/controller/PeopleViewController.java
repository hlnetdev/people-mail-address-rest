package org.example.peoplemailaddress.controller;


import lombok.RequiredArgsConstructor;
import org.example.peoplemailaddress.model.dto.PersonResponseDto;
import org.example.peoplemailaddress.service.PeopleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;


import java.util.List;


@Controller
@RequiredArgsConstructor
public class PeopleViewController {
    private final PeopleService peopleService;

    @GetMapping("/")
    public String index(@RequestParam(value = "name", required = false) String name, Model model) {
        String searchName = name == null ? "" : name.trim();
        List<PersonResponseDto> people = searchName.isEmpty() ?
                List.of() :
                peopleService.findByFullName(searchName);
        model.addAttribute("people", people);
        model.addAttribute("searchName", searchName);
        return "index";
    }
}
