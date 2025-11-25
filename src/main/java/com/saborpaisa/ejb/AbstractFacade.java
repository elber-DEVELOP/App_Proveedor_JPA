package com.saborpaisa.ejb;

import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * Clase abstracta que implementa operaciones CRUD genéricas
 * Patrón AbstractFacade para reutilización de código
 * 
 * @author Sistema Sabor Paisa
 * @version 1.0
 * @param <T> Tipo de entidad gestionada
 */
public abstract class AbstractFacade<T> {

    private Class<T> entityClass;

    public AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    protected abstract EntityManager getEntityManager();

    /**
     * Persiste una nueva entidad en la base de datos
     * @param entity Entidad a crear
     */
    public void create(T entity) {
        getEntityManager().persist(entity);
    }

    /**
     * Actualiza una entidad existente
     * @param entity Entidad a actualizar
     */
    public void edit(T entity) {
        getEntityManager().merge(entity);
    }

    /**
     * Elimina una entidad de la base de datos
     * @param entity Entidad a eliminar
     */
    public void remove(T entity) {
        getEntityManager().remove(getEntityManager().merge(entity));
    }

    /**
     * Busca una entidad por su clave primaria
     * @param id Identificador de la entidad
     * @return Entidad encontrada o null
     */
    public T find(Object id) {
        return getEntityManager().find(entityClass, id);
    }

    /**
     * Obtiene todas las entidades
     * @return Lista de todas las entidades
     */
    public List<T> findAll() {
        jakarta.persistence.criteria.CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        cq.select(cq.from(entityClass));
        return getEntityManager().createQuery(cq).getResultList();
    }

    /**
     * Obtiene un rango de entidades (paginación)
     * @param range Array con inicio y cantidad
     * @return Lista de entidades en el rango especificado
     */
    public List<T> findRange(int[] range) {
        jakarta.persistence.criteria.CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        cq.select(cq.from(entityClass));
        jakarta.persistence.Query q = getEntityManager().createQuery(cq);
        q.setMaxResults(range[1] - range[0] + 1);
        q.setFirstResult(range[0]);
        return q.getResultList();
    }

    /**
     * Cuenta el total de entidades
     * @return Número total de registros
     */
    public int count() {
        jakarta.persistence.criteria.CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        jakarta.persistence.criteria.Root<T> rt = cq.from(entityClass);
        cq.select(getEntityManager().getCriteriaBuilder().count(rt));
        jakarta.persistence.Query q = getEntityManager().createQuery(cq);
        return ((Long) q.getSingleResult()).intValue();
    }
}
