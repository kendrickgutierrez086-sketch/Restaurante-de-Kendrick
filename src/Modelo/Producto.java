/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author kendr
 */
import java.io.Serializable;
 
public abstract class Producto implements Serializable {
    
    private static final long serialVersionUID=1L;

    private String codigo;
    private String nombre;
    private double precio;
    private CategoriaProducto categoria;

    public Producto(String codigo, String nombre, double precio, CategoriaProducto categoria) {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecio(precio);
        this.categoria = categoria;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo==null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Codigo invalido");
        }
        this.codigo=codigo.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre==null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("nombre invalido");
        }
        this.nombre=nombre.trim();
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio<=0) {
            throw new IllegalArgumentException("el precio debe ser mayor que 0");
        }
        this.precio=precio;
    }

    public CategoriaProducto getCategoria() {
        return categoria;
    }

    public abstract String getDetalleEspecifico();

    @Override
    public String toString() {
        return codigo+" - "+nombre+" (L "+precio+")";
    }
}
