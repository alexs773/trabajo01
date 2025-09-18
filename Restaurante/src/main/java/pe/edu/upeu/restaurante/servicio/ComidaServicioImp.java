package pe.edu.upeu.restaurante.servicio;

import org.springframework.stereotype.Service;
import pe.edu.upeu.restaurante.modelo.Comida;
import pe.edu.upeu.restaurante.repositorio.ComidaRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ComidaServicioImp extends ComidaRepository implements ComidaServicioI {

    @Override
    public void save(Comida comida) {
        super.comidas.add(comida);
    }

    @Override
    public List<Comida> findAll() {
        if (super.comidas.isEmpty()) {
            return super.findAll();
        }
        return super.comidas;
    }

    @Override
    public Comida update(Comida comida, int index) {
        return super.comidas.set(index, comida);
    }

    @Override
    public void delete(int index) {
        super.comidas.remove(index);
    }

    @Override
    public Comida findById(int index) {
        return super.comidas.get(index);
    }

    @Override
    public List<Comida> findByCategoria(String categoria) {
        return super.comidas.stream()
                .filter(comida -> comida.getCategoria().toString().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    @Override
    public List<Comida> findByPrecioRange(double precioMin, double precioMax) {
        return super.comidas.stream()
                .filter(comida -> comida.getPrecio().get() >= precioMin && comida.getPrecio().get() <= precioMax)
                .collect(Collectors.toList());
    }
}