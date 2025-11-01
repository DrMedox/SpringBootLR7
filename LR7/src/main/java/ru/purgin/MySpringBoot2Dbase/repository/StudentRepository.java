package ru.purgin.MySpringBoot2Dbase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.purgin.MySpringBoot2Dbase.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
