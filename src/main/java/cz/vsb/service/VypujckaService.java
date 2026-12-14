package cz.vsb.service;

import cz.vsb.entity.Ctenar;
import cz.vsb.entity.Exemplar;
import cz.vsb.entity.Vypujcka;
import cz.vsb.repository.MyRepository;
import cz.vsb.repository.VypujckaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.LocalDate;
import java.util.List;

/**
 * Služba s opravdovou byznys logikou: výpůjčka a vrácení mění DVĚ entity
 * (Vypujcka + Exemplar) a díky @Transactional (zděděno z MyService)
 * se buď uloží obě změny, nebo žádná.
 */
@ApplicationScoped
public class VypujckaService extends MyService<Vypujcka> {

    @Inject
    VypujckaRepository repository;

    @Inject
    ExemplarService exemplarService;

    @Override
    protected MyRepository<Vypujcka> getRepository() {
        return repository;
    }

    public List<Vypujcka> findAktivni() {
        return repository.findAktivni();
    }

    public List<Vypujcka> findVracene() {
        return repository.findVracene();
    }

    /** Půjčí exemplář čtenáři ode dneška. */
    public Vypujcka vypujcit(Ctenar ctenar, Exemplar exemplar) {
        if (ctenar == null || exemplar == null)
            return null;


        Exemplar e = exemplarService.findById(exemplar.getId());
        if (e == null || e.isPujceny())
            return null;

        Vypujcka vypujcka = new Vypujcka();
        vypujcka.setCtenar(ctenar);
        vypujcka.setExemplar(e);
        vypujcka.setDatumVypujceni(LocalDate.now());
        repository.create(vypujcka);

        e.setPujceny(true);
        return vypujcka;
    }

    /** Označí výpůjčku jako vrácenou a exemplář jako znovu dostupný. */
    public void vratit(Long vypujckaId) {
        Vypujcka v = repository.findById(vypujckaId);
        if (v == null || v.isVracena()) {
            return;
        }
        v.setDatumVraceni(LocalDate.now());
        v.getExemplar().setPujceny(false);
        // Žádné update() není potřeba: v i jeho exemplář jsou SPRAVOVANÉ entity
        // (načtené v této transakci), JPA změny při commitu uloží sama.
    }
}
