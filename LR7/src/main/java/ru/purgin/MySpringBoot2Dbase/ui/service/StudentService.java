package ru.purgin.MySpringBoot2Dbase.ui.service;

import ru.purgin.MySpringBoot2Dbase.ui.model.Student;
import java.util.List;

public interface StudentService {
    List<Student> findAll();
    Student findById(Long id);
    Student save(Student s);
    Student update(Student s);
    void deleteById(Long id);
}
