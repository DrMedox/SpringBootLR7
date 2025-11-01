package ru.purgin.MySpringBoot2Dbase.dao;

import org.springframework.stereotype.Repository;
import ru.purgin.MySpringBoot2Dbase.entity.Discipline;
import ru.purgin.MySpringBoot2Dbase.repository.DisciplineRepository;

import java.util.List;

@Repository
public class DisciplineDAOImpl implements DisciplineDAO {

    private final DisciplineRepository repo;

    public DisciplineDAOImpl(DisciplineRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Discipline> getAll() {
        return repo.findAll();
    }

    @Override
    public Discipline getOne(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Discipline not found: " + id));
    }

    @Override
    public long count() {
        return repo.count();
    }

    @Override
    public Discipline save(Discipline body) {
        body.setId(null);               // гарантируем создание новой записи
        return repo.save(body);
    }

    @Override
    public Discipline update(Discipline body) {
        Integer id = body.getId();
        if (id == null || !repo.existsById(id)) {
            throw new RuntimeException("Discipline not found for update: " + id);
        }
        return repo.save(body);         // полная замена
    }

    @Override
    public Discipline patch(Discipline patch) {
        Integer id = patch.getId();
        Discipline d = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Discipline not found: " + id));

        // частичное обновление только непустых полей
        if (patch.getName() != null)     d.setName(patch.getName());
        if (patch.getSemester() != null) d.setSemester(patch.getSemester());
        if (patch.getHours() != null)    d.setHours(patch.getHours());

        return repo.save(d);
    }

    @Override
    public void deleteById(Integer id) {
        repo.deleteById(id);
    }
}
