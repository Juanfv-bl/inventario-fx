package inventario.util;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.sql.SQLException;

public final class Alertas {

    private Alertas() {
    }

    public static void informacion(String mensaje) {
        mostrar(Alert.AlertType.INFORMATION, "Operación exitosa", mensaje);
    }

    public static void advertencia(String mensaje) {
        mostrar(Alert.AlertType.WARNING, "Atención", mensaje);
    }

    public static void error(String mensaje) {
        mostrar(Alert.AlertType.ERROR, "Ocurrió un problema", mensaje);
    }

    public static boolean confirmar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensaje, ButtonType.YES, ButtonType.NO);
        alerta.setTitle("Confirmar acción");
        alerta.setHeaderText(null);
        return alerta.showAndWait().filter(b -> b == ButtonType.YES).isPresent();
    }

    public static void manejarError(Exception e) {
        if (e instanceof NumberFormatException) {
            advertencia("El precio y el stock deben ser números válidos (el stock debe ser un número entero).");
        } else if (e instanceof IllegalArgumentException) {
            advertencia(e.getMessage());
        } else if (e instanceof SQLException) {
            error("No se pudo completar la operación con la base de datos. "
                    + "Verifique que MySQL esté en ejecución y que la configuración de conexión sea correcta.\n\n"
                    + "Detalle: " + e.getMessage());
        } else {
            error("Se produjo un error inesperado: " + e.getMessage());
        }
    }

    private static void mostrar(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
