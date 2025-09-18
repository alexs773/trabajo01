package pe.edu.upeu.restaurante.servicio;

import pe.edu.upeu.restaurante.modelo.Comida;
import java.util.List;

public interface ComidaServicioI {
    void save(Comida comida);
    List<Comida> findAll();
    Comida update(Comida comida, int index); // Actualiza
    void delete(int index);
    Comida findById(int index);
    List<Comida> findByCategoria(String categoria);
    List<Comida> findByPrecioRange(double precioMin, double precioMax);
}