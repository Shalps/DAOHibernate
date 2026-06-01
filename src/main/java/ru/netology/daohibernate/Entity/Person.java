package ru.netology.daohibernate.Entity;

import jakarta.persistence.Column;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.io.Serializable;

@Entity
@Data
@Table(name = "PERSONS")
@NoArgsConstructor
@AllArgsConstructor
public class Person  {

    @EmbeddedId
    private PersonID id;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "city_of_living", length = 100)
    private String cityOfLiving;
}
