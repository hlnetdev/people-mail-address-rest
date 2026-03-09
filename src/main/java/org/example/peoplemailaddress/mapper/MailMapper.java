package org.example.peoplemailaddress.mapper;

import org.example.peoplemailaddress.model.dto.MailDto;
import org.example.peoplemailaddress.model.entity.Mail;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel ="spring")
public interface MailMapper {
    List<MailDto> mailsToDtoList(List<Mail> emails);
    List<Mail> dtoToMailList(List<MailDto> dtos);
}
