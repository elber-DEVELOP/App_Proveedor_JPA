package com.saborpaisa.servlets;

import com.saborpaisa.entities.Proveedor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet que maneja todas las operaciones CRUD para la entidad Proveedor
 * Operaciones: listar, crear, editar, eliminar, buscar
 * 
 * @author Sistema Sabor Paisa
 * @version 1.0
 */
@WebServlet(name = "ProveedorServlet", urlPatterns = {"/proveedor"})
public class ProveedorServlet extends HttpServlet {

    private EntityManagerFactory emf;

    @Override
    public void init() throws ServletException {
        super.init();
        try {
            emf = Persistence.createEntityManagerFactory("SaborPaisaPU");
        } catch (Exception e) {
            throw new ServletException("Error al inicializar EntityManagerFactory: " + e.getMessage(), e);
        }
    }

    @Override
    public void destroy() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
        super.destroy();
    }

    /**
     * Procesa las peticiones GET: listar y buscar proveedores
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        try {
            if (action == null || action.equals("listar")) {
                listarProveedores(request, response);
            } else if (action.equals("editar")) {
                mostrarFormularioEditar(request, response);
            } else if (action.equals("eliminar")) {
                eliminarProveedor(request, response);
            } else if (action.equals("buscar")) {
                buscarProveedores(request, response);
            } else {
                listarProveedores(request, response);
            }
        } catch (Exception e) {
            manejarError(request, response, e);
        }
    }

    /**
     * Procesa las peticiones POST: crear y actualizar proveedores
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        
        try {
            if (action.equals("crear")) {
                crearProveedor(request, response);
            } else if (action.equals("actualizar")) {
                actualizarProveedor(request, response);
            } else {
                listarProveedores(request, response);
            }
        } catch (Exception e) {
            manejarError(request, response, e);
        }
    }

    /**
     * Lista todos los proveedores
     */
    private void listarProveedores(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Proveedor> query = em.createNamedQuery("Proveedor.findAll", Proveedor.class);
            List<Proveedor> proveedores = query.getResultList();
            request.setAttribute("proveedores", proveedores);
            request.setAttribute("totalProveedores", proveedores.size());
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } finally {
            em.close();
        }
    }

    /**
     * Crea un nuevo proveedor
     */
    private void crearProveedor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String nombre = request.getParameter("nombre");
        String nit = request.getParameter("nit");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");

        // Validaciones
        if (nombre == null || nombre.trim().isEmpty()) {
            request.setAttribute("error", "El nombre es obligatorio");
            listarProveedores(request, response);
            return;
        }

        // Validar que el NIT no exista
        if (nit != null && !nit.trim().isEmpty() && existeNit(nit, null)) {
            request.setAttribute("error", "El NIT '" + nit + "' ya está registrado");
            listarProveedores(request, response);
            return;
        }

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Proveedor proveedor = new Proveedor();
            proveedor.setNombre(nombre.trim());
            proveedor.setNit(nit != null && !nit.trim().isEmpty() ? nit.trim() : null);
            proveedor.setTelefono(telefono != null && !telefono.trim().isEmpty() ? telefono.trim() : null);
            proveedor.setDireccion(direccion != null && !direccion.trim().isEmpty() ? direccion.trim() : null);

            em.persist(proveedor);
            tx.commit();
            
            request.setAttribute("success", "Proveedor creado exitosamente");
            listarProveedores(request, response);
            
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            request.setAttribute("error", "Error al crear el proveedor: " + e.getMessage());
            listarProveedores(request, response);
        } finally {
            em.close();
        }
    }

    /**
     * Muestra el formulario para editar un proveedor
     */
    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.trim().isEmpty()) {
            request.setAttribute("error", "ID de proveedor no válido");
            listarProveedores(request, response);
            return;
        }

        EntityManager em = emf.createEntityManager();
        try {
            Integer id = Integer.parseInt(idStr);
            Proveedor proveedor = em.find(Proveedor.class, id);
            
            if (proveedor == null) {
                request.setAttribute("error", "Proveedor no encontrado");
                listarProveedores(request, response);
                return;
            }

            request.setAttribute("proveedorEditar", proveedor);
            listarProveedores(request, response);
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "ID de proveedor no válido");
            listarProveedores(request, response);
        } finally {
            em.close();
        }
    }

    /**
     * Actualiza un proveedor existente
     */
    private void actualizarProveedor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        String nit = request.getParameter("nit");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");

        if (idStr == null || idStr.trim().isEmpty()) {
            request.setAttribute("error", "ID de proveedor no válido");
            listarProveedores(request, response);
            return;
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            request.setAttribute("error", "El nombre es obligatorio");
            listarProveedores(request, response);
            return;
        }

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            Integer id = Integer.parseInt(idStr);
            tx.begin();
            Proveedor proveedor = em.find(Proveedor.class, id);
            
            if (proveedor == null) {
                tx.rollback();
                request.setAttribute("error", "Proveedor no encontrado");
                listarProveedores(request, response);
                return;
            }

            // Validar que el NIT no exista en otro proveedor
            if (nit != null && !nit.trim().isEmpty() && existeNit(nit, id)) {
                tx.rollback();
                request.setAttribute("error", "El NIT '" + nit + "' ya está registrado en otro proveedor");
                listarProveedores(request, response);
                return;
            }

            proveedor.setNombre(nombre.trim());
            proveedor.setNit(nit != null && !nit.trim().isEmpty() ? nit.trim() : null);
            proveedor.setTelefono(telefono != null && !telefono.trim().isEmpty() ? telefono.trim() : null);
            proveedor.setDireccion(direccion != null && !direccion.trim().isEmpty() ? direccion.trim() : null);

            em.merge(proveedor);
            tx.commit();
            
            request.setAttribute("success", "Proveedor actualizado exitosamente");
            listarProveedores(request, response);
            
        } catch (NumberFormatException e) {
            if (tx.isActive()) tx.rollback();
            request.setAttribute("error", "ID de proveedor no válido");
            listarProveedores(request, response);
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            request.setAttribute("error", "Error al actualizar el proveedor: " + e.getMessage());
            listarProveedores(request, response);
        } finally {
            em.close();
        }
    }

    /**
     * Elimina un proveedor
     */
    private void eliminarProveedor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.trim().isEmpty()) {
            request.setAttribute("error", "ID de proveedor no válido");
            listarProveedores(request, response);
            return;
        }

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            Integer id = Integer.parseInt(idStr);
            tx.begin();
            Proveedor proveedor = em.find(Proveedor.class, id);
            
            if (proveedor == null) {
                tx.rollback();
                request.setAttribute("error", "Proveedor no encontrado");
                listarProveedores(request, response);
                return;
            }

            em.remove(proveedor);
            tx.commit();
            
            request.setAttribute("success", "Proveedor eliminado exitosamente");
            listarProveedores(request, response);
            
        } catch (NumberFormatException e) {
            if (tx.isActive()) tx.rollback();
            request.setAttribute("error", "ID de proveedor no válido");
            listarProveedores(request, response);
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            request.setAttribute("error", "Error al eliminar el proveedor: " + e.getMessage());
            listarProveedores(request, response);
        } finally {
            em.close();
        }
    }

    /**
     * Busca proveedores por nombre
     */
    private void buscarProveedores(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String termino = request.getParameter("termino");
        
        if (termino == null || termino.trim().isEmpty()) {
            listarProveedores(request, response);
            return;
        }

        EntityManager em = emf.createEntityManager();
        try {
            List<Proveedor> proveedores = em.createNamedQuery("Proveedor.findByNombre", Proveedor.class)
                .setParameter("nombre", "%" + termino.trim() + "%")
                .getResultList();
            request.setAttribute("proveedores", proveedores);
            request.setAttribute("totalProveedores", proveedores.size());
            request.setAttribute("terminoBusqueda", termino);
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } finally {
            em.close();
        }
    }

    /**
     * Verifica si ya existe un proveedor con el NIT dado
     * @param nit NIT a verificar
     * @param idExcluir ID del proveedor a excluir de la búsqueda (para actualizaciones)
     * @return true si existe otro proveedor con ese NIT
     */
    private boolean existeNit(String nit, Integer idExcluir) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Proveedor> proveedores = em.createNamedQuery("Proveedor.findByNit", Proveedor.class)
                .setParameter("nit", nit)
                .getResultList();
            
            if (idExcluir != null) {
                return proveedores.stream().anyMatch(p -> !p.getIdProveedor().equals(idExcluir));
            }
            return !proveedores.isEmpty();
        } finally {
            em.close();
        }
    }

    /**
     * Maneja los errores generales
     */
    private void manejarError(HttpServletRequest request, HttpServletResponse response, Exception e)
            throws ServletException, IOException {
        
        e.printStackTrace();
        request.setAttribute("error", "Error del sistema: " + e.getMessage());
        listarProveedores(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet para gestión CRUD de Proveedores - Sabor Paisa";
    }
}
