package ru.purgin.MySpringBoot2Dbase.service;

import ru.purgin.MySpringBoot2Dbase.entity.Discipline;

import java.util.List;

public interface DisciplineService {
    List<Discipline> getAll();
    Discipline getOne(Integer id);
    long count();
    Discipline save(Discipline body);
    Discipline update(Discipline body);
    Discipline patch(Discipline patch);
    void deleteById(Integer id);
}
