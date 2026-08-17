package ru.netology.demo.repository;

import org.springframework.stereotype.Repository;
import ru.netology.demo.entity.Person;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

@Repository
public class PersonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Person> getPersonsByCity(String city) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Person> cq = cb.createQuery(Person.class);
        Root<Person> root = cq.from(Person.class);

        cq.select(root).where(cb.equal(root.get("cityOfLiving"), city));

        TypedQuery<Person> query = entityManager.createQuery(cq);
        return query.getResultList();
    }

    public List<Person> getPersonsOlderThan27() {
        String jpql = "SELECT p FROM Person p WHERE p.age > 27 ORDER BY p.age DESC";
        TypedQuery<Person> query = entityManager.createQuery(jpql, Person.class);
        return query.getResultList();
    }
}
