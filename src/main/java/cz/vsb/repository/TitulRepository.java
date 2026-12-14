package cz.vsb.repository;

import cz.vsb.entity.Titul;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TitulRepository extends MyRepository<Titul> {

    public TitulRepository() {
        super(Titul.class);
    }
}
