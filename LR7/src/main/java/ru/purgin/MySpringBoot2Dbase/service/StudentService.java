package ru.purgin.MySpringBoot2Dbase.service;

import ru.purgin.MySpringBoot2Dbase.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAll();
    Student findById(Long id);
    long count();

    Student save(Student student);
    Student update(Student student);
    Student patch(Student patch);
    void deleteById(Long id);

}
