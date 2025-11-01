package ru.purgin.MySpringBoot2Dbase.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import ru.purgin.MySpringBoot2Dbase.entity.Student;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class StudentDAOImpl implements StudentDAO {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Student> findAll() {
        return em.createQuery("select s from Student s", Student.class).getResultList();
    }

    @Override
    public Optional<Student> findById(Integer id) {
        return Optional.ofNullable(em.find(Student.class, id));
    }

    @Override
    public Student save(Student student) {
        em.persist(student);
        return student;
    }

    @Override
    public Student update(Student student) {
        return em.merge(student);
    }

    @Override
    public void deleteById(Integer id) {
        Student s = em.find(Student.class, id);
        if (s != null) {
            em.remove(s);
        }
    }
}
