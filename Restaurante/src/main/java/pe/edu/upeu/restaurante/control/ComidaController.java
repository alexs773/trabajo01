package pe.edu.upeu.restaurante.control;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.util.Callback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import pe.edu.upeu.restaurante.enums.CategoriaComida;
import pe.edu.upeu.restaurante.enums.TipoComida;
import pe.edu.upeu.restaurante.enums.Disponibilidad;
import pe.edu.upeu.restaurante.modelo.Comida;
import pe.edu.upeu.restaurante.servicio.ComidaServicioI;

@Controller
public class ComidaController {

    @FXML
    private ComboBox<CategoriaComida> cbxCategoria;
    @FXML
    private ComboBox<TipoComida> cbxTipoComida;
    @FXML
    private ComboBox<Disponibilidad> cbxDisponibilidad;
    @FXML
    private TableView<Comida> tableView;
    @FXML
    private TextField txtNombre, txtDescripcion, txtPrecio, txtTiempoPreparacion;

    ObservableList<Comida> comidas;
    TableColumn<Comida, String> nombreCol, descripcionCol, categoriaCol, tipoCol, disponibilidadCol;
    TableColumn<Comida, Double> precioCol;
    TableColumn<Comida, Integer> tiempoCol;
    TableColumn<Comida, Void> opcionCol;

    @Autowired
    ComidaServicioI cs;
    int indexE = -1;

    @FXML
    public void initialize() {
        cbxCategoria.getItems().setAll(CategoriaComida.values());
        cbxTipoComida.getItems().setAll(TipoComida.values());
        cbxDisponibilidad.getItems().setAll(Disponibilidad.values());
        definirNombresColumnas();
        listarComidas();
    }

    public void definirNombresColumnas() {
        nombreCol = new TableColumn<>("Nombre");
        descripcionCol = new TableColumn<>("Descripción");
        categoriaCol = new TableColumn<>("Categoría");
        tipoCol = new TableColumn<>("Tipo");
        precioCol = new TableColumn<>("Precio (S/)");
        disponibilidadCol = new TableColumn<>("Disponibilidad");
        tiempoCol = new TableColumn<>("Tiempo (min)");
        opcionCol = new TableColumn<>("Opciones");
        opcionCol.setMinWidth(200);

        tableView.getColumns().addAll(nombreCol, descripcionCol, categoriaCol, tipoCol,
                precioCol, disponibilidadCol, tiempoCol, opcionCol);
    }

    public void agregarAccionBotones() {
        Callback<TableColumn<Comida, Void>, TableCell<Comida, Void>> cellFactory =
                param -> new TableCell<>() {
                    Button btnEditar = new Button("Editar");
                    Button btnEliminar = new Button("Eliminar");
                    {
                        btnEditar.setOnAction((event) -> {
                            Comida comida = getTableView().getItems().get(getIndex());
                            editarComida(comida, getIndex());
                        });
                        btnEliminar.setOnAction((event) -> {
                            eliminarComida(getIndex());
                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            HBox hBox = new HBox(btnEditar, btnEliminar);
                            hBox.setSpacing(10);
                            setGraphic(hBox);
                        }
                    }
                };
        opcionCol.setCellFactory(cellFactory);
    }

    public void editarComida(Comida c, int index) {
        txtNombre.setText(c.getNombre().getValue());
        txtDescripcion.setText(c.getDescripcion().getValue());
        txtPrecio.setText(String.valueOf(c.getPrecio().getValue()));
        txtTiempoPreparacion.setText(String.valueOf(c.getTiempoPreparacion().getValue()));
        cbxCategoria.getSelectionModel().select(c.getCategoria());
        cbxTipoComida.getSelectionModel().select(c.getTipoComida());
        cbxDisponibilidad.getSelectionModel().select(c.getDisponibilidad());
        indexE = index;
    }

    public void listarComidas() {
        nombreCol.setCellValueFactory(cellData -> cellData.getValue().getNombre());
        descripcionCol.setCellValueFactory(cellData -> cellData.getValue().getDescripcion());
        categoriaCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategoria().toString()));
        tipoCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTipoComida().toString()));
        precioCol.setCellValueFactory(cellData -> cellData.getValue().getPrecio().asObject());
        disponibilidadCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDisponibilidad().toString()));
        tiempoCol.setCellValueFactory(cellData -> cellData.getValue().getTiempoPreparacion().asObject());
        agregarAccionBotones();

        comidas = FXCollections.observableArrayList(cs.findAll());
        tableView.setItems(comidas);
    }

    @FXML
    public void crearComida() {
        Comida comida = new Comida();
        comida.setNombre(new SimpleStringProperty(txtNombre.getText()));
        comida.setDescripcion(new SimpleStringProperty(txtDescripcion.getText()));
        comida.setPrecio(new SimpleDoubleProperty(Double.parseDouble(txtPrecio.getText())));
        comida.setTiempoPreparacion(new SimpleIntegerProperty(Integer.parseInt(txtTiempoPreparacion.getText())));
        comida.setCategoria(cbxCategoria.getValue());
        comida.setTipoComida(cbxTipoComida.getValue());
        comida.setDisponibilidad(cbxDisponibilidad.getValue());

        if (indexE == -1) {
            cs.save(comida);
        } else {
            cs.update(comida, indexE);
            indexE = -1;
        }
        limpiarFormulario();
        listarComidas();
    }

    @FXML
    public void limpiarFormulario() {
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtTiempoPreparacion.setText("");
        cbxCategoria.getSelectionModel().clearSelection();
        cbxTipoComida.getSelectionModel().clearSelection();
        cbxDisponibilidad.getSelectionModel().clearSelection();
    }

    public void eliminarComida(int index) {
        cs.delete(index);
        listarComidas();
    }

    @FXML
    public void buscarPorCategoria() {
        String categoria = cbxCategoria.getSelectionModel().getSelectedItem().toString();
        comidas = FXCollections.observableArrayList(cs.findByCategoria(categoria));
        tableView.setItems(comidas);
    }

    @FXML
    public void mostrarTodos() {
        listarComidas();
    }
}