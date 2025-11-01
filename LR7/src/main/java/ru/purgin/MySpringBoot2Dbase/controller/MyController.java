package ru.purgin.MySpringBoot2Dbase.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.purgin.MySpringBoot2Dbase.entity.Student;
import ru.purgin.MySpringBoot2Dbase.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class MyController {

    private final StudentService studentService;

    public MyController(StudentService studentService) {
        this.studentService = studentService;
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        return ResponseEntity.ok(studentService.findAll());
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Student> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.findById(id));
    }

    // COUNT
    @GetMapping("/show-all-lenght")
    public ResponseEntity<Long> getCount() {
        return ResponseEntity.ok(studentService.count());
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student body) {
        Student created = studentService.save(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student body) {
        body.setId(id);
        Student updated = studentService.update(body);
        return ResponseEntity.ok(updated);
    }

    // PATCH
    @PatchMapping("/{id}")
    public ResponseEntity<Student> patch(@PathVariable Long id, @RequestBody Student patch) {
        patch.setId(id);
        Student updated = studentService.patch(patch);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
