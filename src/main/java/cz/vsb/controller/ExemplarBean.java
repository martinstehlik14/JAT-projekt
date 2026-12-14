package cz.vsb.controller;

import cz.vsb.entity.Exemplar;
import cz.vsb.entity.Titul;
import cz.vsb.service.ExemplarService;
import cz.vsb.service.MyService;
import cz.vsb.service.TitulService;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

@Named
@ViewScoped
public class ExemplarBean extends MyBean<Exemplar> {

    @Inject
    ExemplarService service;

    @Inject
    TitulService titulService;

    private List<Titul> tituly;

    @Override
    protected MyService<Exemplar> getService() {
        return service;
    }

    @Override
    protected Exemplar vytvorNovy() {
        return new Exemplar();
    }

    /**
     * Položky pro ComboBox "Titul" (h:selectOneMenu + TitulConverter).
     * Polymorfní dotaz – vrátí knihy i časopisy dohromady.
     */
    public List<Titul> getTituly() {
        if (tituly == null) {
            tituly = titulService.findAll();
        }
        return tituly;
    }
}
