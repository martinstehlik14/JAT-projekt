package cz.vsb;

import cz.vsb.entity.Autor;
import cz.vsb.entity.Casopis;
import cz.vsb.entity.Ctenar;
import cz.vsb.entity.Exemplar;
import cz.vsb.entity.Kniha;
import cz.vsb.entity.Titul;
import cz.vsb.service.AutorService;
import cz.vsb.service.CasopisService;
import cz.vsb.service.CtenarService;
import cz.vsb.service.ExemplarService;
import cz.vsb.service.KnihaService;
import cz.vsb.service.UzivatelService;
import cz.vsb.service.VypujckaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

/**
 * Při startu aplikace naplní prázdnou DB testovacími daty.
 * DB je in-memory a s drop-and-create, takže se to děje při každém nasazení.
 *
 * Testovací přihlášení: admin / admin
 *
 * Data se ukládají přes služby – každé volání je samostatná transakce.
 * Uložená entita pak má ID, a proto ji lze použít jako odkaz v další entitě
 * (např. autor knihy), i když už je odpojená.
 */
@ApplicationScoped
public class DataInitializer {

    @Inject UzivatelService uzivatelService;
    @Inject AutorService autorService;
    @Inject KnihaService knihaService;
    @Inject CasopisService casopisService;
    @Inject ExemplarService exemplarService;
    @Inject CtenarService ctenarService;
    @Inject VypujckaService vypujckaService;

    void onStart(@Observes @Initialized(ApplicationScoped.class) Object event) {
        if (uzivatelService.findByUsername("admin").isPresent()) {
            return; // data už existují
        }
        uzivatelService.registrovat("admin", "admin");

        // --- Autoři ---
        Autor nemcova = autor("Božena", "Němcová");
        Autor capek = autor("Karel", "Čapek");
        Autor hrabal = autor("Bohumil", "Hrabal");

        // --- Knihy (potomek Titul) ---
        Kniha babicka = kniha("Babička", nemcova, 1855, "978-80-7390-123-4", 280);
        Kniha rur = kniha("R.U.R.", capek, 1920, "978-80-7390-234-5", 120);
        Kniha valka = kniha("Válka s mloky", capek, 1936, "978-80-7390-345-6", 304);
        Kniha ostre = kniha("Ostře sledované vlaky", hrabal, 1965, "978-80-7390-456-7", 96);

        // --- Časopisy (druhý potomek Titul) ---
        Casopis vesmir = casopis("Vesmír", 2024, 5, 103);
        Casopis abc = casopis("ABC", 2024, 12, 69);

        // --- Exempláře (vazba 1:N Titul -> Exemplar) ---
        Exemplar e1 = exemplar("INV-0001", babicka, "regál A1");
        exemplar("INV-0002", babicka, "regál A1");
        Exemplar e3 = exemplar("INV-0003", rur, "regál A2");
        exemplar("INV-0004", valka, "regál A2");
        exemplar("INV-0005", ostre, "regál A3");
        exemplar("INV-0006", vesmir, "časopisy");
        exemplar("INV-0007", abc, "časopisy");

        // --- Čtenáři ---
        Ctenar novak = ctenar("Jan", "Novák", "jan.novak@example.com");
        Ctenar svobodova = ctenar("Eva", "Svobodová", "eva.svobodova@example.com");
        ctenar("Petr", "Dvořák", "petr.dvorak@example.com");

        // --- Výpůjčky (přes byznys metodu – nastaví i exemplar.pujceny) ---
        vypujckaService.vypujcit(novak, e1);
        vypujckaService.vypujcit(svobodova, e3);
    }

    private Autor autor(String jmeno, String prijmeni) {
        Autor a = new Autor();
        a.setJmeno(jmeno);
        a.setPrijmeni(prijmeni);
        autorService.create(a);
        return a;
    }

    private Kniha kniha(String nazev, Autor autor, int rok, String isbn, int stran) {
        Kniha k = new Kniha();
        k.setNazev(nazev);
        k.setAutor(autor);
        k.setRokVydani(rok);
        k.setIsbn(isbn);
        k.setPocetStran(stran);
        knihaService.create(k);
        return k;
    }

    private Casopis casopis(String nazev, int rok, int cislo, int rocnik) {
        Casopis c = new Casopis();
        c.setNazev(nazev);
        c.setRokVydani(rok);
        c.setCislo(cislo);
        c.setRocnik(rocnik);
        casopisService.create(c);
        return c;
    }

    private Exemplar exemplar(String inventarniCislo, Titul titul, String umisteni) {
        Exemplar e = new Exemplar();
        e.setInventarniCislo(inventarniCislo);
        e.setTitul(titul);
        e.setUmisteni(umisteni);
        exemplarService.create(e);
        return e;
    }

    private Ctenar ctenar(String jmeno, String prijmeni, String email) {
        Ctenar c = new Ctenar();
        c.setJmeno(jmeno);
        c.setPrijmeni(prijmeni);
        c.setEmail(email);
        ctenarService.create(c);
        return c;
    }
}
