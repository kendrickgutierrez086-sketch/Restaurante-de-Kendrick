/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Guardado;

/**
 *
 * @author kendr
 */
import java.io.File;
import java.io.FileInputStream;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import Modelo.Pedido;
import Modelo.Producto;

public class Guardado {
   
    private static final String CARPETA="datos";
    private static final String ARCHIVO_PRODUCTOS=CARPETA+"/productos.dat";
    private static final String ARCHIVO_PEDIDOS=CARPETA+"/pedidos.dat";

    public static void guardarProductos(ArrayList<Producto> productos) throws IOException {
        guardar(productos, ARCHIVO_PRODUCTOS);
    }

    public static ArrayList<Producto>cargarProductos() throws IOException {
        ArrayList<Producto> productos=(ArrayList<Producto>) cargar(ARCHIVO_PRODUCTOS);
        if (productos==null) {
            
            
            
            return new ArrayList<>();
        }
        return productos;
    }

    public static void guardarPedidos(ArrayList<Pedido> pedidos) throws IOException {
        guardar(pedidos, ARCHIVO_PEDIDOS);
    }

    public static ArrayList<Pedido> cargarPedidos() throws IOException {
        ArrayList<Pedido> pedidos=(ArrayList<Pedido>) cargar(ARCHIVO_PEDIDOS);
        if (pedidos==null) {
            return new ArrayList<>();
        }
        return pedidos;
    }

    private static void guardar(Object objeto, String ruta) throws IOException {
        new File(CARPETA).mkdir(); 
      
        try (ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream(ruta))) {
            out.writeObject(objeto);
        }
    }

    private static Object cargar(String ruta) throws IOException {
        File archivo=new File(ruta);
        if (!archivo.exists()) {
            return null;
        }
        try (ObjectInputStream in=new ObjectInputStream(new FileInputStream(archivo))) {
            return in.readObject();
        } catch (ClassNotFoundException e) {
            
            throw new IOException("El archivo no tiene el formato esperado", e);
        }
    }
    
}
