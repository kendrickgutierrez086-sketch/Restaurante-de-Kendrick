/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**dulces
 *
 * @author kendr
 */
public class Postre extends Producto{
    
    private static final long serialVersionUID=1L;
    private int calorias;

    
    
    public Postre(String codigo, String nombre, double precio, int calorias) {
        super(codigo, nombre, precio, CategoriaProducto.POSTRE);
        setCalorias(calorias);
    }

    public int getCalorias() {
        return calorias;
    }

    public void setCalorias(int calorias) {
        if (calorias <= 0) {
            throw new IllegalArgumentException("La calorias deben ser mayor que 0");
        }
        this.calorias = calorias;
    }

    @Override
    public String getDetalleEspecifico() {
        return "Calorías: "+calorias+" kcal";
    }
}
