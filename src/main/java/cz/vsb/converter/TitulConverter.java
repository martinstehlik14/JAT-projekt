package cz.vsb.converter;

import cz.vsb.entity.Titul;
import cz.vsb.service.TitulService;
import cz.vsb.service.MyService;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;

/** Převádí Titul <-> ID pro ComboBoxy. Použije se automaticky pro každou vlastnost typu Titul. */
@Dependent // bez scope anotace by ho CDI (bean-discovery-mode="annotated") vůbec nenašlo
@FacesConverter(forClass = Titul.class, managed = true)
public class TitulConverter extends MyConverter<Titul> {

    @Inject
    TitulService service;

    @Override
    protected MyService<Titul> getService() {
        return service;
    }
}
