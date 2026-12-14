package cz.vsb.controller;

import cz.vsb.entity.Ctenar;
import cz.vsb.service.CtenarService;
import cz.vsb.service.MyService;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class CtenarBean extends MyBean<Ctenar> {

    @Inject
    CtenarService service;

    @Override
    protected MyService<Ctenar> getService() {
        return service;
    }

    @Override
    protected Ctenar vytvorNovy() {
        return new Ctenar();
    }
}
