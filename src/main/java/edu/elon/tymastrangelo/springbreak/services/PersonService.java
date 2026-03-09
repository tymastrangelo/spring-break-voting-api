package edu.elon.tymastrangelo.springbreak.services;

import edu.elon.tymastrangelo.springbreak.models.Person;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PersonService {
    private final List<Person> personList = new ArrayList<>();

    public Person createPerson(Person newPerson) {
        newPerson.setId(UUID.randomUUID().toString());
        personList.add(newPerson);
        return newPerson;
    }

    public List<Person> getAllPeople() {
        return personList;
    }

    public Person getPersonById(String id) {
        return personList.stream()
                .filter(p -> p.getId() != null && p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}