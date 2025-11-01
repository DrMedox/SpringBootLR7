package ru.purgin.MySpringBoot2Dbase.dao;

import ru.purgin.MySpringBoot2Dbase.entity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentDAO {
    List<Student> findAll();
    Optional<Student> findById(Integer id);
    Student save(Student student);
    Student update(Student student);
    void deleteById(Integer id);
}
