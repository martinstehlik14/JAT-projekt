package cz.vsb.entity;

import jakarta.persistence.Entity;

/** Časopis – potomek Titulu. Místo autora a ISBN má číslo a ročník. */
@Entity
public class Casopis extends Titul {

    private int cislo;

    private int rocnik;

    public int getCislo() {
        return cislo;
    }

    public void setCislo(int cislo) {
        this.cislo = cislo;
    }

    public int getRocnik() {
        return rocnik;
    }

    public void setRocnik(int rocnik) {
        this.rocnik = rocnik;
    }

    @Override
    public String getTyp() {
        return "Časopis";
    }

    @Override
    public String getPopis() {
        return "číslo " + cislo + ", ročník " + rocnik;
    }

    @Override
    public String toString() {
        return getNazev() + " " + cislo + "/" + rocnik;
    }
}
