/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author kendr
 */
public enum ModalidadServicio {
     EN_ESTABLECIMIENTO("Consumo en el establecimiento"),
    A_DOMICILIO("Pedido a domicilio");

    private final String texto;

    ModalidadServicio(String texto) {
        this.texto = texto;
    }

    @Override
    public String toString() {
        return texto;
    }
}
