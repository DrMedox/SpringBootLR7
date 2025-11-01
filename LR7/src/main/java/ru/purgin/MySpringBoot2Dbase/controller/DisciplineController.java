package ru.purgin.MySpringBoot2Dbase.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.purgin.MySpringBoot2Dbase.entity.Discipline;
import ru.purgin.MySpringBoot2Dbase.service.DisciplineService;

import java.util.List;

@RestController
@RequestMapping("/api/disciplines")
public class DisciplineController {

    private final DisciplineService service;

    public DisciplineController(DisciplineService service) {
        this.service = service;
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Discipline>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Discipline> getOne(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getOne(id));
    }

    // COUNT (как в ЛР: show-all-lenght)
    @GetMapping("/show-all-lenght")
    public ResponseEntity<Long> count() {
        return ResponseEntity.ok(service.count());
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Discipline> create(@RequestBody Discipline body) {
        Discipline created = service.save(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // UPDATE: полная замена по id
    @PutMapping("/{id}")
    public ResponseEntity<Discipline> update(@PathVariable Integer id, @RequestBody Discipline body) {
        body.setId(id); // важно
        Discipline updated = service.update(body);
        return ResponseEntity.ok(updated);
    }

    // PATCH: частичное обновление по id
    @PatchMapping("/{id}")
    public ResponseEntity<Discipline> patch(@PathVariable Integer id, @RequestBody Discipline patch) {
        patch.setId(id); // важно
        Discipline updated = service.patch(patch);
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
