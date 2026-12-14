package cz.vsb.service;

import cz.vsb.entity.Ctenar;
import cz.vsb.repository.CtenarRepository;
import cz.vsb.repository.MyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CtenarService extends MyService<Ctenar> {

    @Inject
    CtenarRepository repository;

    @Override
    protected MyRepository<Ctenar> getRepository() {
        return repository;
    }
}
