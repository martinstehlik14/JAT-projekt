package cz.vsb.repository;

import cz.vsb.entity.Casopis;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CasopisRepository extends MyRepository<Casopis> {

    public CasopisRepository() {
        super(Casopis.class);
    }
}
