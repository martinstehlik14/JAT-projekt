package cz.vsb.service;

import cz.vsb.entity.Exemplar;
import cz.vsb.entity.Titul;
import cz.vsb.repository.ExemplarRepository;
import cz.vsb.repository.MyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class ExemplarService extends MyService<Exemplar> {

    @Inject
    ExemplarRepository repository;

    @Override
    protected MyRepository<Exemplar> getRepository() {
        return repository;
    }

    public List<Exemplar> findDostupne() {
        return repository.findDostupne();
    }

    public long countDostupne(Titul titul) {
        return repository.countDostupne(titul);
    }
}
