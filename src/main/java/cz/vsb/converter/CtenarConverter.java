package cz.vsb.converter;

import cz.vsb.entity.Ctenar;
import cz.vsb.service.CtenarService;
import cz.vsb.service.MyService;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;


@Dependent
@FacesConverter(forClass = Ctenar.class, managed = true)
public class CtenarConverter extends MyConverter<Ctenar> {

    @Inject
    CtenarService service;

    @Override
    protected MyService<Ctenar> getService() {
        return service;
    }
}
