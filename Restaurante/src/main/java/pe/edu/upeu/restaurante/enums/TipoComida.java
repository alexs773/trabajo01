package pe.edu.upeu.restaurante.enums;

import lombok.Getter;

@Getter
public enum TipoComida {
    RAPIDA("Comida Rápida"),
    TRADICIONAL("Comida Tradicional"),
    INTERNACIONAL("Comida Internacional"),
    FUSION("Comida Fusión"),
    MARISCOS("Mariscos"),
    CARNES("Carnes");

    private String descripcion;

    TipoComida(String descripcion) {
        this.descripcion = descripcion;
    }
}