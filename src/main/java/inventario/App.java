package inventario;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        Parent raiz = FXMLLoader.load(getClass().getResource("/inventario/view/main.fxml"));
        Scene escena = new Scene(raiz, 1180, 720);
        escena.getStylesheets().add(getClass().getResource("/inventario/css/styles.css").toExternalForm());
        stage.setTitle("Sistema de Gestión de Inventario");
        stage.setMinWidth(1000);
        stage.setMinHeight(640);
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
