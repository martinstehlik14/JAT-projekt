package cz.vsb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

/** Autor knih. Vazba 1:N – jeden autor napsal více knih. */
@Entity
public class Autor extends MyEntity {

    @Column(nullable = false)
    private String jmeno;

    @Column(nullable = false)
    private String prijmeni;

    /** Druhá strana vazby Kniha.autor (cizí klíč je v tabulce Kniha). */
    @OneToMany(mappedBy = "autor")
    private List<Kniha> knihy = new ArrayList<>();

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

    public List<Kniha> getKnihy() {
        return knihy;
    }

    public void setKnihy(List<Kniha> knihy) {
        this.knihy = knihy;
    }

    @Override
    public String toString() {
        return jmeno + " " + prijmeni;
    }
}
