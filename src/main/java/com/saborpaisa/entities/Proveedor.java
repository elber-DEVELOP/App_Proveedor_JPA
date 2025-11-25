package com.saborpaisa.entities;

import jakarta.persistence.*;
import java.io.Serializable;

/**
 * Entidad JPA que mapea la tabla PROVEEDOR de la base de datos sabor_paisa
 * 
 * @author Sistema Sabor Paisa
 * @version 1.0
 */
@Entity
@Table(name = "proveedor", schema = "public")
@NamedQueries({
    @NamedQuery(name = "Proveedor.findAll", 
                query = "SELECT p FROM Proveedor p ORDER BY p.idProveedor"),
    @NamedQuery(name = "Proveedor.findById", 
                query = "SELECT p FROM Proveedor p WHERE p.idProveedor = :idProveedor"),
    @NamedQuery(name = "Proveedor.findByNombre", 
                query = "SELECT p FROM Proveedor p WHERE LOWER(p.nombre) LIKE LOWER(:nombre)"),
    @NamedQuery(name = "Proveedor.findByNit", 
                query = "SELECT p FROM Proveedor p WHERE p.nit = :nit")
})
public class Proveedor implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proveedor", nullable = false)
    private Integer idProveedor;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "nit", unique = true, length = 20)
    private String nit;

    @Column(name = "telefono", length = 15)
    private String telefono;

    @Column(name = "direccion", length = 150)
    private String direccion;

    // Constructores
    public Proveedor() {
    }

    public Proveedor(Integer idProveedor) {
        this.idProveedor = idProveedor;
    }

    public Proveedor(String nombre, String nit, String telefono, String direccion) {
        this.nombre = nombre;
        this.nit = nit;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    // Getters y Setters
    public Integer getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(Integer idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    // hashCode y equals
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProveedor != null ? idProveedor.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Proveedor)) {
            return false;
        }
        Proveedor other = (Proveedor) object;
        if ((this.idProveedor == null && other.idProveedor != null) || 
            (this.idProveedor != null && !this.idProveedor.equals(other.idProveedor))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Proveedor{" + 
               "idProveedor=" + idProveedor + 
               ", nombre=" + nombre + 
               ", nit=" + nit + 
               ", telefono=" + telefono + 
               ", direccion=" + direccion + 
               '}';
    }
}
