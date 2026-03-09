package org.example.peoplemailaddress.repository;

import org.example.peoplemailaddress.model.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PeopleRepository extends JpaRepository<Person, Integer> {
    List<Person> findPersonByFullNameContainingIgnoreCase (String name);
}
