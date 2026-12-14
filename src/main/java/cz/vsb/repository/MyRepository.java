package cz.vsb.repository;

import cz.vsb.entity.MyEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaQuery;

import java.util.List;


public abstract class MyRepository<T extends MyEntity> {

    @PersistenceContext(unitName = "jatPU")
    protected EntityManager em;


    private final Class<T> entityClass;

    protected MyRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public T findById(Long id) {
        return id == null ? null : em.find(entityClass, id);
    }

    public List<T> findAll() {
        CriteriaQuery<T> query = em.getCriteriaBuilder().createQuery(entityClass);
        query.select(query.from(entityClass));
        return em.createQuery(query).getResultList();
    }

    public void create(T entity) {
        em.persist(entity);
    }


    public T update(T entity) {
        return em.merge(entity);
    }


    public void delete(Long id) {
        T entity = findById(id);
        if (entity != null) {
            em.remove(entity);
        }
    }
}
