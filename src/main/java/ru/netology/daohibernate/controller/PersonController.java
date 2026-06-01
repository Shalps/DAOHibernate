package ru.netology.daohibernate.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.daohibernate.Entity.Person;
import ru.netology.daohibernate.Repository.PersonRepository;

import java.util.List;

@RestController
@RequestMapping("/persons")
@AllArgsConstructor
public class PersonController {

   private final PersonRepository personRepository;

   @GetMapping("/by-city")
   public List<Person> getPerson(@RequestParam String city){
return personRepository.getPersonsByCity(city);
   }
}
