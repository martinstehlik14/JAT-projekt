package cz.vsb.controller;

import cz.vsb.entity.MyEntity;
import cz.vsb.service.MyService;
import jakarta.annotation.PostConstruct;

import java.io.Serializable;
import java.util.List;


public abstract class MyBean<T extends MyEntity> implements Serializable {

    private List<T> seznam;
    private T vybrany;

    protected abstract MyService<T> getService();

    protected abstract T vytvorNovy();

    /** Zavolá se jednou po vytvoření beanu a injektování služeb. */
    @PostConstruct
    public void init() {
        nacistSeznam();
        novy();
    }

    protected void nacistSeznam() {
        seznam = getService().findAll();
    }

    /** Vyprázdní formulář pro zadání nového záznamu. */
    public void novy() {
        vybrany = vytvorNovy();
    }

    /** Nahraje řádek z tabulky do formuláře. */
    public void upravit(T entita) {
        vybrany = entita;
    }

    public void ulozit() {
        boolean bylNovy = vybrany.isNew();
        try {
            getService().save(vybrany);
            Zpravy.info("Uloženo.");
            nacistSeznam();
            novy();
        } catch (Exception e) {
            // typicky porušení UNIQUE, např. duplicitní inventární číslo
            Zpravy.chyba("Záznam se nepodařilo uložit (není některá hodnota duplicitní?).");
            if (bylNovy) {
                // persist() už stihl přidělit ID, ale transakce se vrátila –
                // bez vynulování by další "Uložit" zkusilo update neexistujícího řádku
                vybrany.setId(null);
            }
        }
    }

    /*
     * Proč catch (Exception), a ne (RuntimeException):
     * DELETE se do DB pošle až při commitu transakce, tedy AŽ PO doběhnutí
     * metody služby. Porušení cizího klíče pak server ohlásí jako
     * jakarta.transaction.RollbackException – a ta je CHECKED, ne runtime.
     */
    public void smazat(T entita) {
        try {
            getService().delete(entita.getId());
            Zpravy.info("Smazáno.");
        } catch (Exception e) {
            // typicky cizí klíč: autor má knihy, titul má exempláře, čtenář výpůjčky...
            Zpravy.chyba("Záznam nelze smazat, používají ho jiné záznamy.");
        }
        nacistSeznam();
    }

    public List<T> getSeznam() {
        return seznam;
    }

    public T getVybrany() {
        return vybrany;
    }
}
