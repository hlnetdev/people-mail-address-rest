package org.example.peoplemailaddress.repository;

import org.example.peoplemailaddress.model.entity.Mail;
import org.example.peoplemailaddress.model.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MailRepository extends JpaRepository<Mail, Integer> {
    List<Mail> findByPerson (Person person);
}
