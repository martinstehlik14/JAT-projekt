package cz.vsb.controller;

import cz.vsb.entity.Titul;
import cz.vsb.service.ExemplarService;
import cz.vsb.service.TitulService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

/**
 * Veřejný katalog – jen čtení, proto stačí @RequestScoped
 * (při každém zobrazení stránky se data načtou znovu a aktuální).
 */
@Named
@RequestScoped
public class KatalogBean {

    @Inject
    TitulService titulService;

    @Inject
    ExemplarService exemplarService;

    private List<Titul> tituly;

    @PostConstruct
    public void init() {
        tituly = titulService.findAll();
    }

    public List<Titul> getTituly() {
        return tituly;
    }

    /**
     * Volá se z XHTML s parametrem: #{katalogBean.pocetDostupnych(t)}.
     * Počítá se dotazem ve službě, ne přes t.getExemplare().size() –
     * lazy kolekce by mimo transakci vyhodila LazyInitializationException.
     */
    public long pocetDostupnych(Titul titul) {
        return exemplarService.countDostupne(titul);
    }
}
