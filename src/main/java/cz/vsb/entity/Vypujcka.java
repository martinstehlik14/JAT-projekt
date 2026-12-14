package cz.vsb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

/** Jedna výpůjčka: který čtenář, který exemplář, od kdy a kdy vrátil. */
@Entity
public class Vypujcka extends MyEntity {

    @ManyToOne(optional = false)
    private Ctenar ctenar;

    @ManyToOne(optional = false)
    private Exemplar exemplar;

    @Column(nullable = false)
    private LocalDate datumVypujceni;

    /** null = kniha ještě nebyla vrácena. */
    private LocalDate datumVraceni;

    public boolean isVracena() {
        return datumVraceni != null;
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

    public LocalDate getDatumVypujceni() {
        return datumVypujceni;
    }

    public void setDatumVypujceni(LocalDate datumVypujceni) {
        this.datumVypujceni = datumVypujceni;
    }

    public LocalDate getDatumVraceni() {
        return datumVraceni;
    }

    public void setDatumVraceni(LocalDate datumVraceni) {
        this.datumVraceni = datumVraceni;
    }
}
