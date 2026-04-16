module co.edu.poli.examen2_Valbuena {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;
    requires io.github.cdimascio.dotenv.java;

    opens co.edu.poli.examen2_Valbuena.vista to javafx.fxml;
    opens co.edu.poli.examen2_Valbuena.controlador to javafx.fxml;

    exports co.edu.poli.examen2_Valbuena.controlador;
}