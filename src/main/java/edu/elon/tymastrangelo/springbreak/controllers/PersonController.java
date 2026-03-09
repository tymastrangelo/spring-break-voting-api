package edu.elon.tymastrangelo.springbreak.controllers;

import edu.elon.tymastrangelo.springbreak.models.Person;
import edu.elon.tymastrangelo.springbreak.services.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("springbreak")
public class PersonController {

    @Autowired
    private PersonService personService;

    // 6) Create a person
    @PostMapping("person")
    public Person createPerson(@RequestBody Person newPerson) {
        return personService.createPerson(newPerson);
    }

    // 7) Get All People
    @GetMapping("people")
    public List<Person> getAllPeople() {
        return personService.getAllPeople();
    }

    // 8) Get Single Person
    @GetMapping("person/{id}")
    public Person getSinglePerson(@PathVariable String id) {
        Person p = personService.getPersonById(id);
        if (p == null) throw new ResponseStatusException(NOT_FOUND, "Person not found");
        return p;
    }
}