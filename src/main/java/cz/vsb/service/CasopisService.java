package cz.vsb.service;

import cz.vsb.entity.Casopis;
import cz.vsb.repository.CasopisRepository;
import cz.vsb.repository.MyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CasopisService extends MyService<Casopis> {

    @Inject
    CasopisRepository repository;

    @Override
    protected MyRepository<Casopis> getRepository() {
        return repository;
    }
}
