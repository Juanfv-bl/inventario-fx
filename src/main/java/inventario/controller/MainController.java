package inventario.controller;

import inventario.util.Alertas;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class MainController {

    private static final String CLASE_ACTIVO = "nav-button-active";

    @FXML
    private StackPane contenedor;
    @FXML
    private Button btnProductos;
    @FXML
    private Button btnCategorias;

    @FXML
    private void initialize() {
        mostrarProductos();
    }

    @FXML
    private void mostrarProductos() {
        cargarVista("productos.fxml");
        marcarActivo(btnProductos);
    }

    @FXML
    private void mostrarCategorias() {
        cargarVista("categorias.fxml");
        marcarActivo(btnCategorias);
    }

    private void cargarVista(String archivo) {
        try {
            Parent vista = FXMLLoader.load(getClass().getResource("/inventario/view/" + archivo));
            contenedor.getChildren().setAll(vista);
        } catch (IOException e) {
            Alertas.error("No se pudo cargar la vista " + archivo + ": " + e.getMessage());
        }
    }

    private void marcarActivo(Button activo) {
        btnProductos.getStyleClass().remove(CLASE_ACTIVO);
        btnCategorias.getStyleClass().remove(CLASE_ACTIVO);
        activo.getStyleClass().add(CLASE_ACTIVO);
    }
}
