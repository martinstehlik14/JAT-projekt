package cz.vsb.service;

import cz.vsb.entity.Uzivatel;
import cz.vsb.repository.MyRepository;
import cz.vsb.repository.UzivatelRepository;
import cz.vsb.security.PasswordHasher;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Optional;

@ApplicationScoped
public class UzivatelService extends MyService<Uzivatel> {

    @Inject
    UzivatelRepository repository;

    @Override
    protected MyRepository<Uzivatel> getRepository() {
        return repository;
    }

    public Optional<Uzivatel> findByUsername(String username) {
        return repository.findByUsername(username);
    }

    public Uzivatel registrovat(String username, String heslo) {
        Uzivatel u = new Uzivatel();
        u.setUsername(username);
        u.setSalt(PasswordHasher.novaSul());
        u.setPasswordHash(PasswordHasher.hash(heslo, u.getSalt()));
        repository.create(u);
        return u;
    }

    /** Vrátí uživatele, pokud jméno i heslo sedí; jinak prázdný Optional. */
    public Optional<Uzivatel> prihlasit(String username, String heslo) {
        return repository.findByUsername(username)
                .filter(u -> PasswordHasher.overit(heslo, u.getSalt(), u.getPasswordHash()));
    }
}
