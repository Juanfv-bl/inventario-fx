package inventario.controller;

import inventario.model.Categoria;
import inventario.repository.CategoriaRepository;
import inventario.util.Alertas;
import inventario.util.AppContext;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class CategoriaController {

    private final CategoriaRepository repositorio = AppContext.getInstancia().categorias();
    private final ObservableList<Categoria> datos = FXCollections.observableArrayList();

    @FXML
    private TableView<Categoria> tablaCategorias;
    @FXML
    private TableColumn<Categoria, Number> colId;
    @FXML
    private TableColumn<Categoria, String> colNombre;
    @FXML
    private TableColumn<Categoria, String> colDescripcion;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtDescripcion;
    @FXML
    private Button btnRegistrar;
    @FXML
    private Button btnModificar;
    @FXML
    private Button btnEliminar;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getIdCategoria()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colDescripcion.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDescripcion()));
        tablaCategorias.setItems(datos);

        btnModificar.disableProperty().bind(tablaCategorias.getSelectionModel().selectedItemProperty().isNull());
        btnEliminar.disableProperty().bind(tablaCategorias.getSelectionModel().selectedItemProperty().isNull());

        tablaCategorias.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                txtNombre.setText(actual.getNombre());
                txtDescripcion.setText(actual.getDescripcion());
            }
        });

        cargarCategorias();
    }

    @FXML
    private void registrar() {
        try {
            Categoria categoria = new Categoria(txtNombre.getText(), txtDescripcion.getText());
            repositorio.registrar(categoria);
            cargarCategorias();
            limpiar();
            Alertas.informacion("La categoría \"" + categoria.getNombre() + "\" fue registrada correctamente.");
        } catch (SQLException | IllegalArgumentException e) {
            Alertas.manejarError(e);
        }
    }

    @FXML
    private void modificar() {
        Categoria seleccionada = tablaCategorias.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            Alertas.advertencia("Seleccione una categoría de la tabla para modificarla.");
            return;
        }
        try {
            Categoria actualizada = new Categoria(seleccionada.getIdCategoria(),
                    txtNombre.getText(), txtDescripcion.getText());
            repositorio.modificar(actualizada);
            cargarCategorias();
            limpiar();
            Alertas.informacion("La categoría fue modificada correctamente.");
        } catch (SQLException | IllegalArgumentException e) {
            Alertas.manejarError(e);
        }
    }

    @FXML
    private void eliminar() {
        Categoria seleccionada = tablaCategorias.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            Alertas.advertencia("Seleccione una categoría de la tabla para eliminarla.");
            return;
        }
        if (!Alertas.confirmar("¿Desea eliminar la categoría \"" + seleccionada.getNombre() + "\"?")) {
            return;
        }
        try {
            repositorio.eliminar(seleccionada);
            cargarCategorias();
            limpiar();
            Alertas.informacion("La categoría fue eliminada correctamente.");
        } catch (SQLException | IllegalArgumentException e) {
            Alertas.manejarError(e);
        }
    }

    @FXML
    private void limpiar() {
        txtNombre.clear();
        txtDescripcion.clear();
        tablaCategorias.getSelectionModel().clearSelection();
        txtNombre.requestFocus();
    }

    private void cargarCategorias() {
        try {
            datos.setAll(repositorio.listar());
        } catch (SQLException e) {
            Alertas.manejarError(e);
        }
    }
}
