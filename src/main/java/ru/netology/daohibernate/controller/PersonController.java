package ru.netology.daohibernate.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.netology.daohibernate.Entity.Person;
import ru.netology.daohibernate.Entity.PersonID;
import ru.netology.daohibernate.Repository.PersonRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
@AllArgsConstructor
public class PersonController {

    private final PersonRepository personRepository;

    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(@RequestParam String city) {
        return personRepository.findByCityOfLiving(city);
    }

    @GetMapping("/by-age")
    public List<Person> getPersonsByAgeLessThan(@RequestParam Integer age) {
        return personRepository.findByIdAgeLessThanOrderByIdAgeAsc(age);
    }

    @GetMapping("/by-name-surname")
    public ResponseEntity<List<Person>> getPersonsByNameAndSurname(@RequestParam String name,
                                                                   @RequestParam String surname) {
        Optional<List<Person>> byNameAndSurname = personRepository.findById_NameAndId_Surname(name, surname);

        return byNameAndSurname.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Secured("ROLE_READ")
    public List<Person> getALlPerson() {
        return personRepository.findAll();
    }

    @GetMapping("/{name}/{surname}/{age}")
    public ResponseEntity<Person> getPersonById(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable Integer age) {

        return personRepository.findById(new PersonID(name, surname, age))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Secured("ROLE_WRITE")
    public Person createPerson(@RequestBody Person person) {
        return personRepository.save(person);
    }


    @DeleteMapping("/{name}/{surname}/{age}")
    @PreAuthorize("hasAnyRole('ROLE_WRITE','ROLE_DELETE')")
    public ResponseEntity<Object> DeleteById(@PathVariable("name") String name,
                                             @PathVariable("surname") String surname,
                                             @PathVariable("age") Integer age) {

        return personRepository.findById(new PersonID(name, surname, age)).map(person -> {
            personRepository.delete(person);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());

    }

    @PreAuthorize("hasAnyRole('ROLE_WRITE','ROLE_DELETE')")
    @PutMapping("/{name}/{surname}/{age}")
    public ResponseEntity<Person> updatePerson(@PathVariable("name") String name,
                                               @PathVariable("surname") String surname,
                                               @PathVariable("age") Integer age,
                                               @RequestBody Person newDetails) {


        return personRepository.findById(new PersonID(name, surname, age)).map(person ->
        {
            person.setCityOfLiving(newDetails.getCityOfLiving());
            person.setPhoneNumber(newDetails.getPhoneNumber());
            return ResponseEntity.ok(personRepository.save(person));
        }).orElse(ResponseEntity.notFound().build());


    }

    @GetMapping("/verify-user")
    @PreAuthorize("#username==authentication.name")
    public ResponseEntity<String> verifyUser(@RequestParam String username) {
        return ResponseEntity.ok(username + " Доступ предоставлен");
    }


}
