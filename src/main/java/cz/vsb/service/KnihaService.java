package cz.vsb.service;

import cz.vsb.entity.Kniha;
import cz.vsb.repository.KnihaRepository;
import cz.vsb.repository.MyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class KnihaService extends MyService<Kniha> {

    @Inject
    KnihaRepository repository;

    @Override
    protected MyRepository<Kniha> getRepository() {
        return repository;
    }
}
