/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestor;

/**
 *
 * @author kendr
 */

import Guardado.Guardado;
import Modelo.CategoriaProducto;
import Modelo.EstadoPedido;
import Modelo.ModalidadServicio;
import Modelo.Pedido;
import Modelo.Producto;
import java.io.IOException;

import java.util.ArrayList;

public class Gestor {
    
    private ArrayList<Producto> productos;
    private ArrayList<Pedido> pedidos;

    public Gestor() {
        productos=new ArrayList<>();
        pedidos=new ArrayList<>();
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public boolean existeCodigo(String codigo) {
        return buscarProducto(codigo) != null;
    }

    public Producto buscarProducto(String codigo) {
        if (codigo==null) {
            return null;
        }
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return p;
            }
        }
        return null;
    }

    public void agregarProducto(Producto producto) {
        if (producto==null) {
            throw new IllegalArgumentException("Producto invalido");
        }
        if (existeCodigo(producto.getCodigo())) {
            throw new IllegalArgumentException("Ese codigo ya esta en uso " + producto.getCodigo());
        }
        productos.add(producto);
    }

    public ArrayList<Producto> getProductosPorCategoria(CategoriaProducto categoria) {
        ArrayList<Producto> resultado=new ArrayList<>();
        for (Producto p:productos) {
            if (p.getCategoria()==categoria) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    private int siguienteId() {
        int mayor=0;
        for (Pedido p:pedidos) {
            if (p.getId()>mayor) {
                mayor=p.getId();
            }
        }
        return mayor+1;
    }

    public Pedido nuevoPedido(ModalidadServicio modalidad) {
        return new Pedido(siguienteId(), modalidad);
    }

    public void registrarPedido(Pedido pedido) {
        if (pedido==null) {
            throw new IllegalArgumentException("Pedido invalido");
        }
        if (pedido.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener al menos un producto");
        }
        if (buscarPedido(pedido.getId())!=null) {
            throw new IllegalArgumentException("El pedido "+pedido.getId()+" ya esta registrado");
        }
        pedidos.add(pedido);
    }

    public Pedido buscarPedido(int id) {
        for (Pedido p : pedidos) {
            if (p.getId()   ==id) {
                return p;
            }
        }
        return null;
    }

    public void cambiarEstado(int id, EstadoPedido estado) {
        Pedido pedido=buscarPedido(id);
        if (pedido==null) {
            throw new IllegalArgumentException("No existe ese pedido " + id);
        }
        if (estado==null) {
            throw new IllegalArgumentException("Debe elegir un estado");
        }
        pedido.setEstado(estado);
    }

    public void guardarDatos() throws IOException {
        Guardado.guardarProductos(productos);
        Guardado.guardarPedidos(pedidos);
    }

    public void cargarDatos() throws IOException {
        ArrayList<Producto> productosLeidos=Guardado.cargarProductos();
        ArrayList<Pedido> pedidosLeidos=Guardado.cargarPedidos();
        productos=productosLeidos;
        pedidos=pedidosLeidos;
    }
    
}
