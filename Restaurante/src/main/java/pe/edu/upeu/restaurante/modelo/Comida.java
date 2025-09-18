package pe.edu.upeu.restaurante.modelo;

import javafx.beans.property.*;
import pe.edu.upeu.restaurante.enums.CategoriaComida;
import pe.edu.upeu.restaurante.enums.TipoComida;
import pe.edu.upeu.restaurante.enums.Disponibilidad;

public class Comida {
    private StringProperty nombre = new SimpleStringProperty();
    private StringProperty descripcion = new SimpleStringProperty();
    private DoubleProperty precio = new SimpleDoubleProperty();
    private CategoriaComida categoria;
    private TipoComida tipoComida;
    private Disponibilidad disponibilidad;
    private IntegerProperty tiempoPreparacion = new SimpleIntegerProperty();

    // Constructor por defecto
    public Comida() {
    }

    // Constructor con todos los parámetros
    public Comida(StringProperty nombre, StringProperty descripcion, DoubleProperty precio,
                  CategoriaComida categoria, TipoComida tipoComida, Disponibilidad disponibilidad,
                  IntegerProperty tiempoPreparacion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.categoria = categoria;
        this.tipoComida = tipoComida;
        this.disponibilidad = disponibilidad;
        this.tiempoPreparacion = tiempoPreparacion;
    }

    // Getters y Setters
    public StringProperty getNombre() { return nombre; }
    public void setNombre(StringProperty nombre) { this.nombre = nombre; }

    public StringProperty getDescripcion() { return descripcion; }
    public void setDescripcion(StringProperty descripcion) { this.descripcion = descripcion; }

    public DoubleProperty getPrecio() { return precio; }
    public void setPrecio(DoubleProperty precio) { this.precio = precio; }

    public CategoriaComida getCategoria() { return categoria; }
    public void setCategoria(CategoriaComida categoria) { this.categoria = categoria; }

    public TipoComida getTipoComida() { return tipoComida; }
    public void setTipoComida(TipoComida tipoComida) { this.tipoComida = tipoComida; }

    public Disponibilidad getDisponibilidad() { return disponibilidad; }
    public void setDisponibilidad(Disponibilidad disponibilidad) { this.disponibilidad = disponibilidad; }

    public IntegerProperty getTiempoPreparacion() { return tiempoPreparacion; }
    public void setTiempoPreparacion(IntegerProperty tiempoPreparacion) { this.tiempoPreparacion = tiempoPreparacion; }

}