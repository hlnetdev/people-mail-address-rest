package org.example.peoplemailaddress.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name="T_PEOPLE")
@Data
@NoArgsConstructor
public class Person extends BaseEntity {

    @Column(name = "FULL_NAME", length = 90, nullable = false)
    private String fullName;
    @Column(name = "PIN", length = 10)
    private String pin;
}

