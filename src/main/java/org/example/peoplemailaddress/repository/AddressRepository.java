package org.example.peoplemailaddress.repository;

import org.example.peoplemailaddress.model.entity.Address;
import org.example.peoplemailaddress.model.entity.Mail;
import org.example.peoplemailaddress.model.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Integer> {
    List<Address> findByPerson (Person person);
}
