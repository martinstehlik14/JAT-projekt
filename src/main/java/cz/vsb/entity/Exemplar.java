package cz.vsb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

/**
 * Konkrétní fyzický kus titulu (např. jeden ze tří výtisků stejné knihy).
 * Půjčuje se vždy exemplář, ne titul.
 */
@Entity
public class Exemplar extends MyEntity {

    /** Číslo na štítku knihy, např. "INV-0002". */
    @Column(nullable = false, unique = true)
    private String inventarniCislo;

    /** Kde exemplář stojí, např. "regál A3". */
    private String umisteni;

    /** true = je právě půjčený. Nastavuje služba při výpůjčce a vrácení. */
    private boolean pujceny;

    /** Ke kterému titulu exemplář patří (cizí klíč titul_id). */
    @ManyToOne(optional = false)
    private Titul titul;

    /** Historie výpůjček tohoto exempláře. */
    @OneToMany(mappedBy = "exemplar")
    private List<Vypujcka> vypujcky = new ArrayList<>();

    public String getInventarniCislo() {
        return inventarniCislo;
    }

    public void setInventarniCislo(String inventarniCislo) {
        this.inventarniCislo = inventarniCislo;
    }

    public String getUmisteni() {
        return umisteni;
    }

    public void setUmisteni(String umisteni) {
        this.umisteni = umisteni;
    }

    public boolean isPujceny() {
        return pujceny;
    }

    public void setPujceny(boolean pujceny) {
        this.pujceny = pujceny;
    }

    public Titul getTitul() {
        return titul;
    }

    public void setTitul(Titul titul) {
        this.titul = titul;
    }

    public List<Vypujcka> getVypujcky() {
        return vypujcky;
    }

    public void setVypujcky(List<Vypujcka> vypujcky) {
        this.vypujcky = vypujcky;
    }

    @Override
    public String toString() {
        return inventarniCislo + " – " + titul;
    }
}
