package edu.iutcs.cr.service;

import edu.iutcs.cr.domain.Person;
import edu.iutcs.cr.repository.Repository;

import java.util.Set;

public class PersonService<T extends Person> {
    private final Repository<T> repository;

    public PersonService(Repository<T> repository) {
        this.repository = repository;
    }

    public void addPerson(T person) {
        repository.add(person);
    }

    public Set<T> getAll() {
        return repository.findAll();
    }

    public T findById(String id) {
        return repository.findAll().stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
