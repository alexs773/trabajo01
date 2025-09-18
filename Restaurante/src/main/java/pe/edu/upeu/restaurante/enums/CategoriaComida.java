package pe.edu.upeu.restaurante.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
public enum CategoriaComida {
    ENTRADA("Entrada"),
    PRINCIPAL("Plato Principal"),
    POSTRE("Postre"),
    BEBIDA("Bebida"),
    ENSALADA("Ensalada"),
    SOPA("Sopa"),
    SANDWICH("Sandwich"),
    PIZZA("Pizza");

    private String descripcion;

    CategoriaComida(String descripcion) {
        this.descripcion = descripcion;
    }
}