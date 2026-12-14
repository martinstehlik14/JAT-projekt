package cz.vsb.repository;

import cz.vsb.entity.Vypujcka;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class VypujckaRepository extends MyRepository<Vypujcka> {

    public VypujckaRepository() {
        super(Vypujcka.class);
    }

    /** Výpůjčky, které ještě nebyly vráceny. */
    public List<Vypujcka> findAktivni() {
        return em.createQuery("SELECT v FROM Vypujcka v WHERE v.datumVraceni IS NULL", Vypujcka.class)
                .getResultList();
    }

    /** Historie: vrácené výpůjčky, nejnověji vrácené nahoře. */
    public List<Vypujcka> findVracene() {
        return em.createQuery(
                        "SELECT v FROM Vypujcka v WHERE v.datumVraceni IS NOT NULL "
                                + "ORDER BY v.datumVraceni DESC, v.id DESC", Vypujcka.class)
                .getResultList();
    }
}
