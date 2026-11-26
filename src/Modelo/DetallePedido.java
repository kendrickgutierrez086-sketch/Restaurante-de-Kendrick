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
 
public class DetallePedido implements Serializable {
    
    private static final long serialVersionUID=1L;
    private Producto producto;
    private int cantidad;
    public DetallePedido(Producto producto, int cantidad) {
        if (producto==null) {
            throw new IllegalArgumentException("Debe elegir un producto");
        }
        setCantidad(cantidad);
        this.producto=producto;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad<=0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }
        this.cantidad = cantidad;
    }
    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }
    
}
