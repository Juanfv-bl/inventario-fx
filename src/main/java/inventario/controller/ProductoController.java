package inventario.controller;

import inventario.model.Categoria;
import inventario.model.Producto;
import inventario.model.ProductoFactory;
import inventario.repository.CategoriaRepository;
import inventario.repository.ProductoRepository;
import inventario.util.Alertas;
import inventario.util.AppContext;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductoController {

    private static final Categoria TODAS = new Categoria(0, "Todas las categorías", "");

    private final ProductoRepository productoRepositorio = AppContext.getInstancia().productos();
    private final CategoriaRepository categoriaRepositorio = AppContext.getInstancia().categorias();

    private final ObservableList<Producto> datos = FXCollections.observableArrayList();
    private final FilteredList<Producto> filtrados = new FilteredList<>(datos, p -> true);

    @FXML
    private TextField txtBuscar;
    @FXML
    private ComboBox<Categoria> cmbFiltroCategoria;
    @FXML
    private Label lblContador;
    @FXML
    private Label lblTotal;
    @FXML
    private Button btnEditarVentana;

    @FXML
    private TableView<Producto> tablaProductos;
    @FXML
    private TableColumn<Producto, Number> colId;
    @FXML
    private TableColumn<Producto, String> colNombre;
    @FXML
    private TableColumn<Producto, String> colPrecio;
    @FXML
    private TableColumn<Producto, Number> colStock;
    @FXML
    private TableColumn<Producto, String> colTipo;
    @FXML
    private TableColumn<Producto, String> colCategoria;
    @FXML
    private TableColumn<Producto, String> colValor;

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
    private Button btnActualizar;
    @FXML
    private Button btnEliminar;

    @FXML
    private void initialize() {
        configurarTabla();
        cmbTipo.setItems(FXCollections.observableArrayList(Producto.TIPO_FISICO, Producto.TIPO_DIGITAL));

        btnActualizar.disableProperty().bind(tablaProductos.getSelectionModel().selectedItemProperty().isNull());
        btnEliminar.disableProperty().bind(tablaProductos.getSelectionModel().selectedItemProperty().isNull());
        btnEditarVentana.disableProperty().bind(tablaProductos.getSelectionModel().selectedItemProperty().isNull());

        tablaProductos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                cargarFormulario(actual);
            }
        });

        txtBuscar.textProperty().addListener((obs, anterior, actual) -> aplicarFiltro());
        cmbFiltroCategoria.valueProperty().addListener((obs, anterior, actual) -> aplicarFiltro());

        cargarCategorias();
        cargarProductos();
    }

    private void configurarTabla() {
        colId.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getIdProducto()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colPrecio.setCellValueFactory(c -> new SimpleStringProperty(String.format("$%,.2f", c.getValue().getPrecio())));
        colStock.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getStock()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().obtenerTipo()));
        colCategoria.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCategoria().getNombre()));
        colValor.setCellValueFactory(c ->
                new SimpleStringProperty(String.format("$%,.2f", c.getValue().calcularValorInventario())));

        SortedList<Producto> ordenados = new SortedList<>(filtrados);
        ordenados.comparatorProperty().bind(tablaProductos.comparatorProperty());
        tablaProductos.setItems(ordenados);
    }

    private void aplicarFiltro() {
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();
        Categoria categoriaFiltro = cmbFiltroCategoria.getValue();

        filtrados.setPredicate(producto -> {
            boolean coincideTexto = texto.isEmpty()
                    || producto.getNombre().toLowerCase().contains(texto)
                    || producto.getCategoria().getNombre().toLowerCase().contains(texto);
            boolean coincideCategoria = categoriaFiltro == null
                    || categoriaFiltro.getIdCategoria() == 0
                    || producto.getCategoria().equals(categoriaFiltro);
            return coincideTexto && coincideCategoria;
        });
        lblContador.setText(filtrados.size() + " de " + datos.size() + " productos");
    }

    private void cargarCategorias() {
        try {
            ArrayList<Categoria> categorias = categoriaRepositorio.listar();
            Categoria filtroActual = cmbFiltroCategoria.getValue();
            Categoria formularioActual = cmbCategoria.getValue();

            ObservableList<Categoria> opcionesFiltro = FXCollections.observableArrayList();
            opcionesFiltro.add(TODAS);
            opcionesFiltro.addAll(categorias);
            cmbFiltroCategoria.setItems(opcionesFiltro);
            cmbFiltroCategoria.setValue(filtroActual != null && opcionesFiltro.contains(filtroActual)
                    ? filtroActual : TODAS);

            cmbCategoria.setItems(FXCollections.observableArrayList(categorias));
            if (formularioActual != null && categorias.contains(formularioActual)) {
                cmbCategoria.setValue(formularioActual);
            }
        } catch (SQLException e) {
            Alertas.manejarError(e);
        }
    }

    private void cargarProductos() {
        try {
            datos.setAll(productoRepositorio.listar());
            aplicarFiltro();
            lblTotal.setText(String.format("Valor total del inventario físico: $%,.2f",
                    productoRepositorio.calcularValorTotalInventario()));
        } catch (SQLException e) {
            Alertas.manejarError(e);
        }
    }

    private void cargarFormulario(Producto producto) {
        txtNombre.setText(producto.getNombre());
        txtPrecio.setText(BigDecimal.valueOf(producto.getPrecio()).stripTrailingZeros().toPlainString());
        txtStock.setText(String.valueOf(producto.getStock()));
        cmbTipo.setValue(producto.obtenerTipo());
        cmbCategoria.setValue(producto.getCategoria());
    }

    @FXML
    private void registrar() {
        try {
            Producto producto = ProductoFactory.desdeFormulario(cmbTipo.getValue(), 0, txtNombre.getText(),
                    txtPrecio.getText(), txtStock.getText(), cmbCategoria.getValue());
            productoRepositorio.registrar(producto);
            cargarProductos();
            limpiar();
            Alertas.informacion("El producto \"" + producto.getNombre() + "\" fue registrado correctamente.");
        } catch (SQLException | IllegalArgumentException | NullPointerException e) {
            manejar(e);
        }
    }

    @FXML
    private void actualizar() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alertas.advertencia("Seleccione un producto de la tabla para modificarlo.");
            return;
        }
        try {
            Producto actualizado = ProductoFactory.desdeFormulario(cmbTipo.getValue(), seleccionado.getIdProducto(),
                    txtNombre.getText(), txtPrecio.getText(), txtStock.getText(), cmbCategoria.getValue());
            productoRepositorio.modificar(actualizado);
            cargarProductos();
            limpiar();
            Alertas.informacion("El producto fue modificado correctamente.");
        } catch (SQLException | IllegalArgumentException | NullPointerException e) {
            manejar(e);
        }
    }

    @FXML
    private void eliminar() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alertas.advertencia("Seleccione un producto de la tabla para eliminarlo.");
            return;
        }
        if (!Alertas.confirmar("¿Desea eliminar el producto \"" + seleccionado.getNombre() + "\"?")) {
            return;
        }
        try {
            productoRepositorio.eliminar(seleccionado);
            cargarProductos();
            limpiar();
            Alertas.informacion("El producto fue eliminado correctamente.");
        } catch (SQLException | IllegalArgumentException e) {
            Alertas.manejarError(e);
        }
    }

    @FXML
    private void limpiar() {
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();
        cmbTipo.setValue(null);
        cmbCategoria.setValue(null);
        tablaProductos.getSelectionModel().clearSelection();
        txtNombre.requestFocus();
    }

    @FXML
    private void nuevoEnVentana() {
        Categoria filtro = cmbFiltroCategoria.getValue();
        Categoria preseleccion = (filtro != null && filtro.getIdCategoria() != 0) ? filtro : null;
        abrirVentana(null, preseleccion);
    }

    @FXML
    private void editarEnVentana() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alertas.advertencia("Seleccione un producto de la tabla para editarlo.");
            return;
        }
        abrirVentana(seleccionado, seleccionado.getCategoria());
    }

    private void abrirVentana(Producto producto, Categoria categoriaPreseleccionada) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/inventario/view/producto-form.fxml"));
            Parent raiz = loader.load();
            ProductoFormController controlador = loader.getController();
            controlador.iniciar(producto, categoriaPreseleccionada);

            Scene escena = new Scene(raiz);
            escena.getStylesheets().add(getClass().getResource("/inventario/css/styles.css").toExternalForm());
            Stage ventana = new Stage();
            ventana.setTitle(producto == null ? "Registrar producto" : "Modificar producto");
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.initOwner(tablaProductos.getScene().getWindow());
            ventana.setResizable(false);
            ventana.setScene(escena);
            ventana.showAndWait();

            if (controlador.huboCambios()) {
                cargarProductos();
                limpiar();
            }
        } catch (IOException e) {
            Alertas.error("No se pudo abrir el formulario de productos: " + e.getMessage());
        }
    }

    private void manejar(Exception e) {
        if (e instanceof NullPointerException) {
            Alertas.advertencia("Complete todos los campos del formulario, incluyendo el tipo y la categoría.");
        } else {
            Alertas.manejarError(e);
        }
    }
}
