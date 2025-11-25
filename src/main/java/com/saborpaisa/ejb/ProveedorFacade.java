package com.saborpaisa.ejb;

import com.saborpaisa.entities.Proveedor;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * EJB Facade para gestionar operaciones CRUD de la entidad Proveedor
 * Implementa el patrón Session Facade para encapsular la lógica de negocio
 * 
 * @author Sistema Sabor Paisa
 * @version 1.0
 */
@Stateless
public class ProveedorFacade extends AbstractFacade<Proveedor> {

    @PersistenceContext(unitName = "SaborPaisaPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ProveedorFacade() {
        super(Proveedor.class);
    }

    /**
     * Busca un proveedor por su ID
     * @param id ID del proveedor
     * @return Proveedor encontrado o null
     */
    public Proveedor findById(Integer id) {
        return find(id);
    }

    /**
     * Busca proveedores por nombre (búsqueda parcial)
     * @param nombre Nombre a buscar
     * @return Lista de proveedores que coinciden
     */
    public List<Proveedor> findByNombre(String nombre) {
        TypedQuery<Proveedor> query = em.createNamedQuery("Proveedor.findByNombre", Proveedor.class);
        query.setParameter("nombre", "%" + nombre + "%");
        return query.getResultList();
    }

    /**
     * Busca un proveedor por NIT
     * @param nit NIT del proveedor
     * @return Proveedor encontrado o null
     */
    public Proveedor findByNit(String nit) {
        TypedQuery<Proveedor> query = em.createNamedQuery("Proveedor.findByNit", Proveedor.class);
        query.setParameter("nit", nit);
        List<Proveedor> resultados = query.getResultList();
        return resultados.isEmpty() ? null : resultados.get(0);
    }

    /**
     * Obtiene todos los proveedores ordenados por ID
     * @return Lista de todos los proveedores
     */
    @Override
    public List<Proveedor> findAll() {
        TypedQuery<Proveedor> query = em.createNamedQuery("Proveedor.findAll", Proveedor.class);
        return query.getResultList();
    }

    /**
     * Valida si un NIT ya existe en la base de datos
     * @param nit NIT a validar
     * @param idActual ID del proveedor actual (para edición), null para nuevo
     * @return true si el NIT ya existe, false si está disponible
     */
    public boolean existeNit(String nit, Integer idActual) {
        Proveedor proveedor = findByNit(nit);
        if (proveedor == null) {
            return false;
        }
        // Si estamos editando, verificar que no sea el mismo proveedor
        return idActual == null || !proveedor.getIdProveedor().equals(idActual);
    }

    /**
     * Cuenta el total de proveedores registrados
     * @return Cantidad de proveedores
     */
    public int count() {
        return ((Long) em.createQuery("SELECT COUNT(p) FROM Proveedor p").getSingleResult()).intValue();
    }
}
