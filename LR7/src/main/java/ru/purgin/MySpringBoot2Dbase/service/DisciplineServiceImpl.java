package ru.purgin.MySpringBoot2Dbase.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.purgin.MySpringBoot2Dbase.dao.DisciplineDAO;
import ru.purgin.MySpringBoot2Dbase.entity.Discipline;

import java.util.List;

@Service
@Transactional
public class DisciplineServiceImpl implements DisciplineService {

    private final DisciplineDAO dao;

    public DisciplineServiceImpl(DisciplineDAO dao) {
        this.dao = dao;
    }

    @Override
    public List<Discipline> getAll() {
        return dao.getAll();
    }

    @Override
    public Discipline getOne(Integer id) {
        return dao.getOne(id);
    }

    @Override
    public long count() {
        return dao.count();
    }

    @Override
    public Discipline save(Discipline body) {
        return dao.save(body);
    }

    @Override
    public Discipline update(Discipline body) {
        return dao.update(body);
    }

    @Override
    public Discipline patch(Discipline patch) {
        return dao.patch(patch);
    }

    @Override
    public void deleteById(Integer id) {
        dao.deleteById(id);
    }
}
