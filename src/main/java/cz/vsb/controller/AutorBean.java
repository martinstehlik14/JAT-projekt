package cz.vsb.controller;

import cz.vsb.entity.Autor;
import cz.vsb.service.AutorService;
import cz.vsb.service.MyService;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class AutorBean extends MyBean<Autor> {

    @Inject
    AutorService service;

    @Override
    protected MyService<Autor> getService() {
        return service;
    }

    @Override
    protected Autor vytvorNovy() {
        return new Autor();
    }
}
