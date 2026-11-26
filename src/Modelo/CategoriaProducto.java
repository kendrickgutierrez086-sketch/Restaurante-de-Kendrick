package Modelo;

public enum CategoriaProducto {
    PLATO("Plato"),
    BEBIDA("Bebida"),
    POSTRE("Postre");

    private final String texto;

    CategoriaProducto(String texto) {
        this.texto=texto;
    }

    @Override
    public String toString() {
        return texto;
    }
}
