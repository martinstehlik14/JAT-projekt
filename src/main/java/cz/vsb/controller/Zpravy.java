package cz.vsb.controller;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

/** Zkratky pro hlášky, které zobrazí <h:messages> v šabloně. */
public final class Zpravy {

    private Zpravy() {
    }

    public static void info(String text) {
        pridat(FacesMessage.SEVERITY_INFO, text);
    }

    public static void chyba(String text) {
        pridat(FacesMessage.SEVERITY_ERROR, text);
    }

    private static void pridat(FacesMessage.Severity severity, String text) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, text, null));
    }
}
