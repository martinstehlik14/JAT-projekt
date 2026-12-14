package cz.vsb.controller;

import cz.vsb.service.UzivatelService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 * Backing bean přihlašovacího formuláře.
 * @RequestScoped – data formuláře (jméno, heslo) žijí jen během jednoho požadavku,
 * stav "kdo je přihlášený" drží session-scoped PrihlasenyUzivatel.
 */
@Named
@RequestScoped
public class LoginBean {

    @Inject
    UzivatelService uzivatelService;

    @Inject
    PrihlasenyUzivatel prihlasenyUzivatel;

    private String username;
    private String password;

    public String login() {
        return uzivatelService.prihlasit(username, password)
                .map(u -> {
                    prihlasenyUzivatel.prihlasit(u);
                    return "/admin/index?faces-redirect=true";
                })
                .orElseGet(() -> {
                    FacesContext.getCurrentInstance().addMessage(null,
                            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Špatné jméno nebo heslo.", null));
                    return null; // null = zůstat na stejné stránce
                });
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/index?faces-redirect=true";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
