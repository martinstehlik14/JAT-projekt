package cz.vsb.repository;

import cz.vsb.entity.Exemplar;
import cz.vsb.entity.Titul;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class ExemplarRepository extends MyRepository<Exemplar> {

    public ExemplarRepository() {
        super(Exemplar.class);
    }

    /** Exempláře, které jsou v knihovně a dají se půjčit */
    public List<Exemplar> findDostupne() {
        return em.createQuery("SELECT e FROM Exemplar e WHERE e.pujceny = false", Exemplar.class)
                .getResultList();
    }

    /** Kolik exemplářů titulu je volných (pro veřejný katalog). */
    public long countDostupne(Titul titul) {
        return em.createQuery(
                        "SELECT COUNT(e) FROM Exemplar e WHERE e.titul = :titul AND e.pujceny = false", Long.class)
                .setParameter("titul", titul)
                .getSingleResult();
    }
}
