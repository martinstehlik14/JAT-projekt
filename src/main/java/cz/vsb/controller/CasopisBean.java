package cz.vsb.controller;

import cz.vsb.entity.Casopis;
import cz.vsb.service.CasopisService;
import cz.vsb.service.MyService;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class CasopisBean extends MyBean<Casopis> {

    @Inject
    CasopisService service;

    @Override
    protected MyService<Casopis> getService() {
        return service;
    }

    @Override
    protected Casopis vytvorNovy() {
        return new Casopis();
    }
}
