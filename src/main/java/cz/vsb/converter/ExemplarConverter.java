package cz.vsb.converter;

import cz.vsb.entity.Exemplar;
import cz.vsb.service.ExemplarService;
import cz.vsb.service.MyService;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;


@Dependent
@FacesConverter(forClass = Exemplar.class, managed = true)
public class ExemplarConverter extends MyConverter<Exemplar> {

    @Inject
    ExemplarService service;

    @Override
    protected MyService<Exemplar> getService() {
        return service;
    }
}
