package cz.vsb.controller;

import cz.vsb.entity.Autor;
import cz.vsb.entity.Kniha;
import cz.vsb.service.AutorService;
import cz.vsb.service.KnihaService;
import cz.vsb.service.MyService;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

@Named
@ViewScoped
public class KnihaBean extends MyBean<Kniha> {

    @Inject
    KnihaService service;

    @Inject
    AutorService autorService;

    private List<Autor> autori;

    @Override
    protected MyService<Kniha> getService() {
        return service;
    }

    @Override
    protected Kniha vytvorNovy() {
        return new Kniha();
    }

    /**
     * Položky pro ComboBox "Autor" (h:selectOneMenu + AutorConverter).
     * Načte se jen jednou – getter volá stránka při vykreslení mnohokrát.
     */
    public List<Autor> getAutori() {
        if (autori == null) {
            autori = autorService.findAll();
        }
        return autori;
    }
}
