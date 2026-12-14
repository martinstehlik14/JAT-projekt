package cz.vsb.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

/** Kniha – potomek Titulu. Má vlastní sloupce isbn a pocetStran a autora. */
@Entity
public class Kniha extends Titul {

    private String isbn;

    private int pocetStran;

    /** Každá kniha má jednoho autora; autor může mít víc knih. */
    @ManyToOne
    private Autor autor;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPocetStran() {
        return pocetStran;
    }

    public void setPocetStran(int pocetStran) {
        this.pocetStran = pocetStran;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String getTyp() {
        return "Kniha";
    }

    @Override
    public String getPopis() {
        return (autor != null ? autor + ", " : "") + pocetStran + " stran";
    }
}
