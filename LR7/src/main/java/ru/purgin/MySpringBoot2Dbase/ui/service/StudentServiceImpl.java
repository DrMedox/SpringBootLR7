package ru.purgin.MySpringBoot2Dbase.ui.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.purgin.MySpringBoot2Dbase.ui.model.Student;
import ru.purgin.MySpringBoot2Dbase.ui.repo.StudentRepository;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Student> findAll() {
        return repo.findAll();
    }

    @Override
    public Student findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }

    @Override
    public Student save(Student s) {
        return repo.save(s);
    }

    @Override
    public Student update(Student s) {
        if (s.getId() == null || !repo.existsById(s.getId())) {
            throw new IllegalArgumentException("Student not found for update: " + s.getId());
        }
        return repo.save(s);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
