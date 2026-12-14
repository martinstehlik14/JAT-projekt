package cz.vsb.repository;

import cz.vsb.entity.Uzivatel;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class UzivatelRepository extends MyRepository<Uzivatel> {

    public UzivatelRepository() {
        super(Uzivatel.class);
    }

    public Optional<Uzivatel> findByUsername(String username) {
        return em.createNamedQuery(Uzivatel.FIND_BY_USERNAME, Uzivatel.class)
                .setParameter("username", username)
                .getResultStream()
                .findFirst();
    }
}
