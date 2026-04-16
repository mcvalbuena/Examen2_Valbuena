package co.edu.poli.examen2_Valbuena.vista;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/co/edu/poli/examen2_Valbuena/vista/FormInmueble.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Gestión de Inmuebles");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}