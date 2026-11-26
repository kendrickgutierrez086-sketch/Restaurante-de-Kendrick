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
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Pedido implements Serializable {
    private static final long serialVersionUID=1L;
    private int id;
    private LocalDateTime fecha;
    private ArrayList<DetallePedido> detalles;
    private ModalidadServicio modalidad;
    private EstadoPedido estado;

    public Pedido(int id, ModalidadServicio modalidad) {
        if (modalidad == null) {
            throw new IllegalArgumentException("Debe elegir la modalidad del servicio");
        }
        this.id = id;
        this.modalidad = modalidad;
        this.fecha = LocalDateTime.now();
        this.detalles = new ArrayList<>();
        this.estado = EstadoPedido.PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public ArrayList<DetallePedido> getDetalles() {
        return detalles;
    }

    public ModalidadServicio getModalidad() {
        return modalidad;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public void agregarProducto(Producto producto, int cantidad) {
        if (producto==null) {
            throw new IllegalArgumentException("Debe elegir un producto");
        }
        
        if (cantidad<=0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }
        for (DetallePedido d : detalles) {
            if (d.getProducto().getCodigo().equals(producto.getCodigo())) {
                d.setCantidad(d.getCantidad() + cantidad);
                return;
            }
        }
        detalles.add(new DetallePedido(producto, cantidad));
    }

    public void eliminarProducto(int posicion) {
        detalles.remove(posicion);
    }
    
    
//recursividad
    public double getTotal() {
        return calcularTotal(0);
    }
    private double calcularTotal(int posicion) {
        if (posicion>=detalles.size()) {
            return 0;
        }
        return detalles.get(posicion).getSubtotal()+calcularTotal(posicion+1);
    }
}
