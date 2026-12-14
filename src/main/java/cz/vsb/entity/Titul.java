package cz.vsb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

/**
 * Titul v katalogu knihovny – společný předek knih a časopisů.
 *
 * DĚDIČNOST namapovaná do DB: strategie JOINED vytvoří tabulky
 * Titul (společné sloupce), Kniha a Casopis (jen jejich vlastní sloupce),
 * propojené stejným ID.
 *
 * Třída je abstraktní – v knihovně neexistuje "jen titul", vždy je to
 * konkrétně kniha nebo časopis.
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Titul extends MyEntity {

    @Column(nullable = false)
    private String nazev;

    private int rokVydani;

    /** Fyzické kusy tohoto titulu. Druhá strana vazby je Exemplar.titul. */
    @OneToMany(mappedBy = "titul")
    private List<Exemplar> exemplare = new ArrayList<>();

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public int getRokVydani() {
        return rokVydani;
    }

    public void setRokVydani(int rokVydani) {
        this.rokVydani = rokVydani;
    }

    public List<Exemplar> getExemplare() {
        return exemplare;
    }

    public void setExemplare(List<Exemplar> exemplare) {
        this.exemplare = exemplare;
    }

    /** "Kniha" / "Časopis" – pro katalog. Každý potomek vrací svoje. */
    public abstract String getTyp();

    /** Krátký popis podle typu (autor u knihy, číslo u časopisu) – pro katalog. */
    public abstract String getPopis();

    @Override
    public String toString() {
        return nazev;
    }
}
