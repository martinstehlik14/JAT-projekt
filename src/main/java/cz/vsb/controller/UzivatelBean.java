package cz.vsb.controller;

import cz.vsb.entity.Uzivatel;
import cz.vsb.service.UzivatelService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * Ukázkový backing bean neveřejné stránky: View -> Bean -> Service -> Repository.
 * @ViewScoped – žije, dokud uživatel zůstává na stejné stránce (přežije AJAX
 * i odeslání formuláře), proto se hodí pro editační formuláře a výběry v ComboBoxech.
 */
@Named
@ViewScoped
public class UzivatelBean implements Serializable {

    @Inject
    UzivatelService uzivatelService;

    private List<Uzivatel> uzivatele;

    @PostConstruct
    void init() {
        uzivatele = uzivatelService.findAll();
    }

    public List<Uzivatel> getUzivatele() {
        return uzivatele;
    }
}
