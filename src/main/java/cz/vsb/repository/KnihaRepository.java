package cz.vsb.repository;

import cz.vsb.entity.Kniha;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class KnihaRepository extends MyRepository<Kniha> {

    public KnihaRepository() {
        super(Kniha.class);
    }
}
