package cz.vsb.service;

import cz.vsb.entity.Autor;
import cz.vsb.repository.AutorRepository;
import cz.vsb.repository.MyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AutorService extends MyService<Autor> {

    @Inject
    AutorRepository repository;

    @Override
    protected MyRepository<Autor> getRepository() {
        return repository;
    }
}
