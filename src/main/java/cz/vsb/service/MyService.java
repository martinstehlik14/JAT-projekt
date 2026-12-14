package cz.vsb.service;

import cz.vsb.entity.MyEntity;
import cz.vsb.repository.MyRepository;
import jakarta.transaction.Transactional;

import java.util.List;

/**
 * Generická služba – HRANICE TRANSAKCE.
 *
 * Každá veřejná metoda (i v potomcích) běží v jedné transakci; když služba
 * volá víc repozitářů, buď projde všechno, nebo se vše vrátí.
 * @Transactional je @Inherited, takže platí i pro potomky.
 *
 * Proč abstraktní getRepository() a ne @Inject MyRepository&lt;T&gt;?
 * CDI neumí injektovat typ s typovou proměnnou T – konkrétní repozitář
 * si proto injektuje až potomek, který T zná.
 *
 * Potomek:
 * <pre>
 * &#64;ApplicationScoped
 * public class AutorService extends MyService&lt;Autor&gt; {
 *     &#64;Inject AutorRepository repository;
 *     &#64;Override protected MyRepository&lt;Autor&gt; getRepository() { return repository; }
 * }
 * </pre>
 */
@Transactional
public abstract class MyService<T extends MyEntity> {

    protected abstract MyRepository<T> getRepository();

    public T findById(Long id) {
        return getRepository().findById(id);
    }

    public List<T> findAll() {
        return getRepository().findAll();
    }

    public void create(T entity) {
        getRepository().create(entity);
    }

    public T update(T entity) {
        return getRepository().update(entity);
    }

    /** Uloží novou i existující entitu podle toho, zda už má ID. */
    public T save(T entity) {
        if (entity.isNew()) {
            create(entity);
            return entity;
        }
        return update(entity);
    }

    public void delete(Long id) {
        getRepository().delete(id);
    }
}
