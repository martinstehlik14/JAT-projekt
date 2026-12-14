package cz.vsb.controller;

import cz.vsb.entity.Ctenar;
import cz.vsb.entity.Exemplar;
import cz.vsb.entity.Vypujcka;
import cz.vsb.service.CtenarService;
import cz.vsb.service.ExemplarService;
import cz.vsb.service.VypujckaService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * Stránka výpůjček: nahoře formulář "půjčit" (dva ComboBoxy),
 * dole tabulka nevrácených výpůjček s tlačítkem "Vrátit".
 *
 * Nedědí z MyBean – nejde o obyčejný CRUD, ale o byznys operace
 * vypujcit() a vratit() z VypujckaService.
 */
@Named
@ViewScoped
public class VypujckaBean implements Serializable {

    @Inject
    VypujckaService vypujckaService;

    @Inject
    CtenarService ctenarService;

    @Inject
    ExemplarService exemplarService;

    // hodnoty vybrané v ComboBoxech (převádí je CtenarConverter a ExemplarConverter)
    private Ctenar ctenar;
    private Exemplar exemplar;

    // položky ComboBoxů a tabulky
    private List<Ctenar> ctenari;
    private List<Exemplar> dostupneExemplare;
    private List<Vypujcka> aktivni;
    private List<Vypujcka> historie;

    @PostConstruct
    public void init() {
        ctenari = ctenarService.findAll();
        nacist();
    }

    /** Obnoví seznamy, které se po půjčení / vrácení mění. */
    private void nacist() {
        dostupneExemplare = exemplarService.findDostupne();
        aktivni = vypujckaService.findAktivni();
        historie = vypujckaService.findVracene();
    }

    public void vypujcit() {
        Vypujcka v = vypujckaService.vypujcit(ctenar, exemplar);
        if (v == null) {
            Zpravy.chyba("Exemplář se nepodařilo půjčit (už je půjčený?).");
        } else {
            Zpravy.info("Půjčeno: " + v.getExemplar() + " → " + v.getCtenar());
            ctenar = null;
            exemplar = null;
        }
        nacist();
    }

    public void vratit(Vypujcka v) {
        vypujckaService.vratit(v.getId());
        Zpravy.info("Vráceno: " + v.getExemplar());
        nacist();
    }

    public Ctenar getCtenar() {
        return ctenar;
    }

    public void setCtenar(Ctenar ctenar) {
        this.ctenar = ctenar;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public void setExemplar(Exemplar exemplar) {
        this.exemplar = exemplar;
    }

    public List<Ctenar> getCtenari() {
        return ctenari;
    }

    public List<Exemplar> getDostupneExemplare() {
        return dostupneExemplare;
    }

    public List<Vypujcka> getAktivni() {
        return aktivni;
    }

    public List<Vypujcka> getHistorie() {
        return historie;
    }
}
