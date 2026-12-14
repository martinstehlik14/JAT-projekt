package cz.vsb.repository;

import cz.vsb.entity.Autor;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AutorRepository extends MyRepository<Autor> {

    public AutorRepository() {
        super(Autor.class);
    }
}
