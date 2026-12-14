package cz.vsb.converter;

import cz.vsb.entity.Autor;
import cz.vsb.service.AutorService;
import cz.vsb.service.MyService;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;


@Dependent
@FacesConverter(forClass = Autor.class, managed = true)
public class AutorConverter extends MyConverter<Autor> {

    @Inject
    AutorService service;

    @Override
    protected MyService<Autor> getService() {
        return service;
    }
}
