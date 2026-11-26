/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author kendr
 */
public class Plato extends Producto {
    
    private static final long serialVersionUID=1L;

    private int tiempoPreparacion;

    public Plato(String codigo, String nombre, double precio, int tiempoPreparacion) {
        super(codigo, nombre, precio, CategoriaProducto.PLATO);
        setTiempoPreparacion(tiempoPreparacion);
    }

    public int getTiempoPreparacion() {
        return tiempoPreparacion;
    }

    public void setTiempoPreparacion(int tiempoPreparacion) {
        if (tiempoPreparacion <= 0) {
            throw new IllegalArgumentException("El tiempo de preparacion debe ser mayor que 0");
        }
        this.tiempoPreparacion=tiempoPreparacion;
    }

    @Override
    public String getDetalleEspecifico() {
        return "Preparación: "+tiempoPreparacion+" min";
    }
}
