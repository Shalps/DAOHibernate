package ru.netology.daohibernate.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.daohibernate.Entity.Person;
import ru.netology.daohibernate.Entity.PersonID;
import java.util.List;
import java.util.Optional;


@Repository
public interface PersonRepository extends JpaRepository<Person, PersonID> {

    List<Person> findByCityOfLiving(String city);

    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(Integer age);

    Optional<List<Person>> findById_NameAndId_Surname(String name, String surname);
}
