package ru.netology.daohibernate.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ru.netology.daohibernate.Entity.Person;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class PersonRepository {
    @PersistenceContext
    private EntityManager entityManager;


    public List<Person> getPersonsByCity(String city) {

        List<Person> persons = entityManager.createQuery("SELECT p FROM Person p", Person.class).getResultList();

        if (city == null || persons.isEmpty()) {
            return Collections.emptyList();
        }

        return persons.stream().filter(person -> city.equalsIgnoreCase(person.getCityOfLiving())
        ).collect(Collectors.toList());
    }

}
