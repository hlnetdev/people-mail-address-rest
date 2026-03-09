package org.example.peoplemailaddress.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.peoplemailaddress.exception.PersonNotFoundException;
import org.example.peoplemailaddress.mapper.AddressMapper;
import org.example.peoplemailaddress.mapper.MailMapper;
import org.example.peoplemailaddress.mapper.PersonMapper;
import org.example.peoplemailaddress.model.dto.PersonCreateDto;
import org.example.peoplemailaddress.model.dto.PersonResponseDto;
import org.example.peoplemailaddress.model.dto.PersonUpdateDto;
import org.example.peoplemailaddress.model.entity.Address;
import org.example.peoplemailaddress.model.entity.Mail;
import org.example.peoplemailaddress.model.entity.Person;
import org.example.peoplemailaddress.repository.AddressRepository;
import org.example.peoplemailaddress.repository.MailRepository;
import org.example.peoplemailaddress.repository.PeopleRepository;
import org.example.peoplemailaddress.service.PeopleService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class PeopleServiceImpl implements PeopleService {
    private final PeopleRepository peopleRepository;
    private final MailRepository mailRepository;
    private final AddressRepository addressRepository;
    private final PersonMapper personMapper;
    private final MailMapper mailMapper;
    private final AddressMapper addressMapper;


    @Override
    public PersonResponseDto getPerson(Integer id) {
        Person person = peopleRepository.findById(id).orElseThrow(() -> new PersonNotFoundException(id));
        List<Mail> emails = mailRepository.findByPerson(person);
        List<Address> addresses = addressRepository.findByPerson(person);
        return toResponseDto(person, emails, addresses);
    }

    @Override
    public List<PersonResponseDto> findByFullName(String name) {
        List<Person> people = peopleRepository.findPersonByFullNameContainingIgnoreCase(name);
        if (people.isEmpty()) {
            log.info("No people with name {} found", name);
            return List.of();
        }
        return people.stream().
                map(p -> toResponseDto(p, mailRepository.findByPerson(p), addressRepository.findByPerson(p)))
                .toList();
    }

    @Override
    public PersonResponseDto createPerson(PersonCreateDto personCreateDto) {
        Person person = personMapper.toEntity(personCreateDto.personDto());
        Person saved = peopleRepository.save(person);
        List<Mail> emails = mailMapper.dtoToMailList(personCreateDto.emails());
        emails.forEach(email -> email.setPerson(saved));
        mailRepository.saveAll(emails);
        List<Address> addresses = addressMapper.dtoToAddressList(personCreateDto.addresses());
        addresses.forEach(address -> address.setPerson(saved));
        addressRepository.saveAll(addresses);
        return getPerson(saved.getId());
    }

    @Override
    public PersonResponseDto updatePerson(Integer id, PersonUpdateDto personUpdateDto) {
        Person person = peopleRepository.findById(id).orElseThrow(() -> new PersonNotFoundException(id));
        personMapper.updatePersonFromDto(personUpdateDto.personDto(), person);
        peopleRepository.flush();

        List<Mail> existingMails = mailRepository.findByPerson(person);
        mailRepository.deleteAll(existingMails);
        if (personUpdateDto.emails() != null && !personUpdateDto.emails().isEmpty()) {
            List<Mail> newMails = mailMapper.dtoToMailList(personUpdateDto.emails());
            newMails.forEach(m -> m.setPerson(person));
            mailRepository.saveAll(newMails);
        }

        addressRepository.findByPerson(person).forEach(addressRepository::delete);
        if (personUpdateDto.addresses() != null && !personUpdateDto.addresses().isEmpty()) {
            List<Address> newAddresses = addressMapper.dtoToAddressList(personUpdateDto.addresses());
            newAddresses.forEach(a -> a.setPerson(person));
            addressRepository.saveAll(newAddresses);
        }

        return getPerson(person.getId());
    }

    @Override
    public void deletePerson(Integer id) {
        if(!peopleRepository.existsById(id)){
            throw new PersonNotFoundException(id);
        }
        peopleRepository.deleteById(id);
                log.info("Deleted person with id {}",id);
    }

    private PersonResponseDto toResponseDto(Person person, List<Mail> emails, List<Address> addresses) {
        return new PersonResponseDto(
                person.getId(),
                person.getFullName(),
                person.getPin(),
                mailMapper.mailsToDtoList(emails),
                addressMapper.addressesToDtoList(addresses));
    }
}
