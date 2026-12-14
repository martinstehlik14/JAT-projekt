package cz.vsb.controller;

import cz.vsb.entity.Uzivatel;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;

/**
 * Kdo je přihlášený – jedna instance na HTTP session (tj. na uživatele).
 * Drží jen ID a jméno, ne celou entitu (ta by v session zastarávala).
 */
@Named
@SessionScoped
public class PrihlasenyUzivatel implements Serializable {

    private Long id;
    private String username;

    public void prihlasit(Uzivatel u) {
        this.id = u.getId();
        this.username = u.getUsername();
    }

    public boolean isPrihlasen() {
        return id != null;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }
}
