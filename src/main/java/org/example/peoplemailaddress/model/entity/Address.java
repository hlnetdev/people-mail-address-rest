package org.example.peoplemailaddress.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "T_ADDRESSES")
@Data
@NoArgsConstructor
public class Address extends BaseEntity{

    @ManyToOne
    @JoinColumn(name = "T_PEOPLE_ID", nullable = false)
    private Person person;

    @Column(name = "ADDR_TYPE", length = 5)
    private String addrType;

    @Column(name = "ADDR_INFO", length = 300)
    private String addrInfo;

}