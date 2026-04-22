package org.example.javaweb_ss13_bai1.repository.impl;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import lombok.RequiredArgsConstructor;
import org.example.javaweb_ss13_bai1.model.Person;
import org.example.javaweb_ss13_bai1.repository.IPersonRepository;
import org.hibernate.SessionFactory;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@Transactional
@RequiredArgsConstructor
public class PersonRepository implements IPersonRepository {
    private final SessionFactory sessionFactory;

    @Override
    public List<Person> findAll() {
        Session session = sessionFactory.getCurrentSession();
        List<Person> list = session.createQuery("from Person",Person.class).list();
        return list;


    }

    @Override
    public void save(Person person) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(person);

    }
}
