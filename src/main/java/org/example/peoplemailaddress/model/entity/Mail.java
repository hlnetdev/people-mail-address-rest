package org.example.peoplemailaddress.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "T_MAILS")
@Data
@NoArgsConstructor
public class Mail extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "T_PEOPLE_ID", nullable = false)
    private Person person;
    @Column(name = "EMAIL_TYPE", length = 5)
    private String emailType;
    @Column(name = "EMAIL", length = 40)
    private String email;
}

