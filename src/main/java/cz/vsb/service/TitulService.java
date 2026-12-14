package cz.vsb.service;

import cz.vsb.entity.Titul;
import cz.vsb.repository.TitulRepository;
import cz.vsb.repository.MyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TitulService extends MyService<Titul> {

    @Inject
    TitulRepository repository;

    @Override
    protected MyRepository<Titul> getRepository() {
        return repository;
    }
}
