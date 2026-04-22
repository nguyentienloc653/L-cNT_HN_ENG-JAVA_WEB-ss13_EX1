package org.example.javaweb_ss13_bai1.repository;

import org.example.javaweb_ss13_bai1.model.Person;

import java.util.List;

public interface IPersonRepository {
    List<Person> findAll();
    void save(Person person);
}
