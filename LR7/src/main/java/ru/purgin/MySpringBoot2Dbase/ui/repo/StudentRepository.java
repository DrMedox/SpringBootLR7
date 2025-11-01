package ru.purgin.MySpringBoot2Dbase.ui.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.purgin.MySpringBoot2Dbase.ui.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> { }
