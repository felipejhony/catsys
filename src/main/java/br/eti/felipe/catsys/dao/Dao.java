package br.eti.felipe.catsys.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

public class Dao<T> {

    @PersistenceContext(unitName = "catsysPersistenceUnit")
    protected EntityManager em;

    private final Class<T> entityClass;

    public Dao(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Transactional
    public void salvar(T entidade) {
        em.persist(entidade);
    }

    @Transactional
    public T atualizar(T entidade) {
        return em.merge(entidade);
    }

    @Transactional
    public void deletar(Long id) {
        T entidade = buscarPorId(id);
        if (entidade != null) {
            em.remove(em.contains(entidade) ? entidade : em.merge(entidade));
        }
    }

    public T buscarPorId(Long id) {
        return em.find(entityClass, id);
    }

    public List<T> listarTodos() {
        String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";
        return em.createQuery(jpql, entityClass).getResultList();
    }
}