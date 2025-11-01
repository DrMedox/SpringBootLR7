package ru.purgin.MySpringBoot2Dbase.dao;

import ru.purgin.MySpringBoot2Dbase.entity.Discipline;

import java.util.List;

public interface DisciplineDAO {
    List<Discipline> getAll();
    Discipline getOne(Integer id);
    long count();
    Discipline save(Discipline body);
    Discipline update(Discipline body);     // body.id обязателен
    Discipline patch(Discipline patch);     // patch.id обязателен
    void deleteById(Integer id);
}
