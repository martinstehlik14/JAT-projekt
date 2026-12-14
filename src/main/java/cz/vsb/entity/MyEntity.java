package cz.vsb.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.io.Serializable;

/**
 * Společný předek všech entit – dodává jim ID.
 *
 * @MappedSuperclass: tato třída NEMÁ vlastní tabulku, sloupec "id" se jen
 * zkopíruje do tabulky každého potomka. Nejde tedy o "dědičnost namapovanou
 * do DB" ze zadání – na to je potřeba hierarchie entit s @Inheritance.
 */
@MappedSuperclass

public abstract class MyEntity implements Serializable {

    @Id
    @GeneratedValue
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isNew() {
        return id == null;
    }

    /**
     * Dvě entity jsou stejné, pokud jde o stejný řádek v DB:
     * - obě už mají ID (nové, neuložené entity se rovnají jen samy sobě),
     * - ID jsou stejná,
     * - třídy patří do stejné hierarchie (jedna je předkem/potomkem druhé).
     *   Díky tomu se nerovná Autor(5) a Kniha(5), ale rovná se Osoba(5)
     *   a Zakaznik(5) – při @Inheritance sdílí celá hierarchie jednu řadu ID.
     *   Pokrývá to i Hibernate proxy, které jsou podtřídou entity.
     * - ID se čte přes getId(), ne přímo z pole: u lazy proxy je pole prázdné
     *   a skutečnou hodnotu vrátí až getter.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MyEntity other)) {
            return false;
        }
        boolean stejnaHierarchie = getClass().isAssignableFrom(other.getClass())
                || other.getClass().isAssignableFrom(getClass());
        return stejnaHierarchie && getId() != null && getId().equals(other.getId());
    }

    /**
     * Konstanta – hashCode se nesmí změnit, když entita při persist() dostane ID
     * (jinak by se "ztratila" v HashSetu), a musí být stejný pro entitu i její
     * proxy (ty mají jinou getClass()). Pro malé kolekce je to výkonově v pořádku.
     */
    @Override
    public int hashCode() {
        return 31;
    }





}
