package inventario.controller;

import inventario.model.Categoria;
import inventario.model.Producto;
import inventario.model.ProductoFactory;
import inventario.repository.CategoriaRepository;
import inventario.repository.ProductoRepository;
import inventario.util.Alertas;
import inventario.util.AppContext;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductoFormController {

    private final ProductoRepository productoRepositorio = AppContext.getInstancia().productos();
    private final CategoriaRepository categoriaRepositorio = AppContext.getInstancia().categorias();

    private Producto productoEnEdicion;
    private boolean cambios;

    @FXML
    private Label lblTitulo;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtPrecio;
    @FXML
    private TextField txtStock;
    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private ComboBox<Categoria> cmbCategoria;
    @FXML
    private Button btnGuardar;

    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList(Producto.TIPO_FISICO, Producto.TIPO_DIGITAL));
    }

    public void iniciar(Producto producto, Categoria categoriaPreseleccionada) {
        this.productoEnEdicion = producto;
        try {
            ArrayList<Categoria> categorias = categoriaRepositorio.listar();
            cmbCategoria.setItems(FXCollections.observableArrayList(categorias));
        } catch (SQLException e) {
            Alertas.manejarError(e);
        }

        if (producto == null) {
            lblTitulo.setText("Registrar producto");
            btnGuardar.setText("Registrar");
        } else {
            lblTitulo.setText("Modificar producto");
            btnGuardar.setText("Guardar cambios");
            txtNombre.setText(producto.getNombre());
            txtPrecio.setText(BigDecimal.valueOf(producto.getPrecio()).stripTrailingZeros().toPlainString());
            txtStock.setText(String.valueOf(producto.getStock()));
            cmbTipo.setValue(producto.obtenerTipo());
        }
        if (categoriaPreseleccionada != null) {
            cmbCategoria.setValue(categoriaPreseleccionada);
        }
    }

    public boolean huboCambios() {
        return cambios;
    }

    @FXML
    private void guardar() {
        try {
            int id = productoEnEdicion == null ? 0 : productoEnEdicion.getIdProducto();
            Producto producto = ProductoFactory.desdeFormulario(cmbTipo.getValue(), id, txtNombre.getText(),
                    txtPrecio.getText(), txtStock.getText(), cmbCategoria.getValue());
            if (productoEnEdicion == null) {
                productoRepositorio.registrar(producto);
            } else {
                productoRepositorio.modificar(producto);
            }
            cambios = true;
            Alertas.informacion(productoEnEdicion == null
                    ? "El producto fue registrado correctamente."
                    : "El producto fue modificado correctamente.");
            cerrar();
        } catch (NullPointerException e) {
            Alertas.advertencia("Complete todos los campos del formulario, incluyendo el tipo y la categoría.");
        } catch (SQLException | IllegalArgumentException e) {
            Alertas.manejarError(e);
        }
    }

    @FXML
    private void cancelar() {
        cerrar();
    }

    private void cerrar() {
        ((Stage) txtNombre.getScene().getWindow()).close();
    }
}
