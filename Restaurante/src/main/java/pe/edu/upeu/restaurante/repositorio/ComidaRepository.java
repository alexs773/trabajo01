package pe.edu.upeu.restaurante.repositorio;

import javafx.beans.property.*;
import pe.edu.upeu.restaurante.enums.CategoriaComida;
import pe.edu.upeu.restaurante.enums.TipoComida;
import pe.edu.upeu.restaurante.enums.Disponibilidad;
import pe.edu.upeu.restaurante.modelo.Comida;

import java.util.ArrayList;
import java.util.List;

public class ComidaRepository {
    protected List<Comida> comidas = new ArrayList<>();

    public List<Comida> findAll() {
        if (comidas.isEmpty()) {

            comidas.add(new Comida(
                    new SimpleStringProperty("Ceviche de Pescado"),
                    new SimpleStringProperty("Ceviche fresco con pescado del día, cebolla, cilantro y ají"),
                    new SimpleDoubleProperty(25.50),
                    CategoriaComida.PRINCIPAL,
                    TipoComida.TRADICIONAL,
                    Disponibilidad.DISPONIBLE,
                    new SimpleIntegerProperty(15)
            ));
        }
        return comidas;
    }
}