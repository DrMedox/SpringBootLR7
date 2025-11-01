package ru.purgin.MySpringBoot2Dbase.service;

import org.springframework.stereotype.Service;
import ru.purgin.MySpringBoot2Dbase.entity.Student;
import ru.purgin.MySpringBoot2Dbase.repository.StudentRepository;

import java.util.List;

@Service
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
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }

    @Override
    public long count() {
        return repo.count();
    }

    @Override
    public Student save(Student student) {
        student.setId(null);
        return repo.save(student);
    }

    @Override
    public Student patch(Student patch) {
        Student s = repo.findById(patch.getId())
                .orElseThrow(() -> new RuntimeException("Student not found: " + patch.getId()));

        if (patch.getName() != null)     s.setName(patch.getName());
        if (patch.getSurname() != null)  s.setSurname(patch.getSurname());
        if (patch.getFaculty() != null)  s.setFaculty(patch.getFaculty());
        if (patch.getAge() != null)      s.setAge(patch.getAge());

        return repo.save(s);
    }

    @Override
    public Student update(Student student) {
        // Проверка на существование
        Long id = student.getId();
        if (id == null || !repo.existsById(id)) {
            throw new RuntimeException("Student not found for update: " + id);
        }
        return repo.save(student);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
