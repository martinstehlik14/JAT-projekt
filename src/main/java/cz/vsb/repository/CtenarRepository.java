package cz.vsb.repository;

import cz.vsb.entity.Ctenar;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CtenarRepository extends MyRepository<Ctenar> {

    public CtenarRepository() {
        super(Ctenar.class);
    }
}
