package cz.vsb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

/**
 * Čtenář – člověk, který si půjčuje knihy.
 * Nepřihlašuje se do systému (to dělá knihovník = Uzivatel).
 */
@Entity
public class Ctenar extends MyEntity {

    @Column(nullable = false)
    private String jmeno;

    @Column(nullable = false)
    private String prijmeni;

    private String email;

    /** Všechny výpůjčky čtenáře (aktuální i vrácené). */
    @OneToMany(mappedBy = "ctenar")
    private List<Vypujcka> vypujcky = new ArrayList<>();

    public String getJmeno() {
        return jmeno;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public String getPrijmeni() {
        return prijmeni;
    }

    public void setPrijmeni(String prijmeni) {
        this.prijmeni = prijmeni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Vypujcka> getVypujcky() {
        return vypujcky;
    }

    public void setVypujcky(List<Vypujcka> vypujcky) {
        this.vypujcky = vypujcky;
    }

    @Override
    public String toString() {
        return jmeno + " " + prijmeni;
    }
}
