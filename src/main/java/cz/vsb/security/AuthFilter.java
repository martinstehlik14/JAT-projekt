package cz.vsb.security;

import cz.vsb.controller.PrihlasenyUzivatel;
import jakarta.inject.Inject;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Hlídá neveřejnou část: každý požadavek na /admin/* bez přihlášení
 * přesměruje na přihlašovací stránku.
 */
@WebFilter("/admin/*")
public class AuthFilter extends HttpFilter {

    @Inject
    PrihlasenyUzivatel prihlasenyUzivatel;

    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        if (prihlasenyUzivatel.isPrihlasen()) {
            chain.doFilter(req, res);
        } else {
            res.sendRedirect(req.getContextPath() + "/login.xhtml");
        }
    }
}
