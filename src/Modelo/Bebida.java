package Modelo;

public class Bebida extends Producto {

    private static final long serialVersionUID=1L;
    private int tamañoMl;

    public Bebida(String codigo,String nombre,double precio,int tamanoMl) {
        super(codigo,nombre,precio,CategoriaProducto.BEBIDA);
        setTamañoMl(tamanoMl);
    }

    public int getTamañoMl() {
        return tamañoMl;
    }

    public void setTamañoMl(int tamañoMl) {
        if(tamañoMl<=0) {
            throw new IllegalArgumentException("El tamaño debe ser mayor que 0");
        }
        this.tamañoMl=tamañoMl;
    }

    @Override
    public String getDetalleEspecifico() {
        return "Tamaño: "+tamañoMl+" ml";
    }
}
