package cz.vsb.converter;

import cz.vsb.entity.MyEntity;
import cz.vsb.service.MyService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;


public abstract class MyConverter<T extends MyEntity> implements Converter<T> {

    protected abstract MyService<T> getService();

    @Override
    public T getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return getService().findById(Long.valueOf(value));
        } catch (NumberFormatException e) {
            throw new ConverterException(
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Neplatná hodnota: " + value, null), e);
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, T value) {
        if (value == null || value.getId() == null) {
            return "";
        }
        return value.getId().toString();
    }
}
