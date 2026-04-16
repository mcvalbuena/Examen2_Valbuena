package co.edu.poli.examen2_Valbuena.controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import co.edu.poli.examen2_Valbuena.modelo.Apartamento;
import co.edu.poli.examen2_Valbuena.modelo.Casa;
import co.edu.poli.examen2_Valbuena.modelo.Inmueble;
import co.edu.poli.examen2_Valbuena.modelo.Propietario;
import co.edu.poli.examen2_Valbuena.servicios.DAOInmueble;
import co.edu.poli.examen2_Valbuena.servicios.DAOPropietario;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

public class ControlFormInmueble {

    @FXML private Button bttConsulta;
    @FXML private TextField txtNumero1;
    @FXML private TextArea txtAreaResultado;

    @FXML private Button bttCreacion;
    @FXML private TextField txtNumero2;
    @FXML private TextField txtExtra;
    @FXML private DatePicker datepk1;
    @FXML private ComboBox<Propietario> cmbPropietario;
    @FXML private RadioButton radioApartamento;
    @FXML private RadioButton radioCasa;
    @FXML private ToggleGroup tipo;

    private DAOInmueble daoInmueble;
    private DAOPropietario daoPropietario;

    @FXML
    private void initialize() {
        daoInmueble = new DAOInmueble();
        daoPropietario = new DAOPropietario();

        datepk1.setValue(LocalDate.now());

        try {
            List<Propietario> lista = daoPropietario.readall();
            if (lista != null) {
                cmbPropietario.getItems().setAll(lista);
            }
        } catch (Exception e) {
            mostrarAlerta("Error cargando propietarios: " + e.getMessage());
        }

        txtNumero1.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) validarSoloNumeros(txtNumero1);
        });

        txtNumero2.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) validarSoloNumeros(txtNumero2);
        });

        txtExtra.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) validarSoloNumeros(txtExtra);
        });
    }

    @FXML
    private void pressConsulta(ActionEvent event) {
        txtAreaResultado.setText("");

        if (txtNumero1.getText().isBlank()) {
            mostrarAlerta("Ingrese número de inmueble");
            return;
        }

        try {
            int numero = Integer.parseInt(txtNumero1.getText());
            Inmueble i = daoInmueble.readone(numero);

            if (i != null) {
                txtAreaResultado.setText(i.toString());
            } else {
                mostrarAlerta("No existe el número de inmueble");
            }

        } catch (Exception e) {
            mostrarAlerta("Error en consulta: " + e.getMessage());
        }
    }

    @FXML
    private void pressCreacion(ActionEvent event) {

        String numeroStr = txtNumero2.getText().trim();
        String extraStr = txtExtra.getText().trim();

        if (numeroStr.isEmpty()) {
            mostrarAlerta("⚠ Ingrese el número del inmueble.");
            return;
        }

        if (extraStr.isEmpty()) {
            mostrarAlerta("⚠ Ingrese el número de piso o cantidad de pisos.");
            return;
        }

        if (datepk1.getValue() == null) {
            mostrarAlerta("⚠ Seleccione la fecha de compra.");
            return;
        }

        if (!radioApartamento.isSelected() && !radioCasa.isSelected()) {
            mostrarAlerta("⚠ Seleccione tipo de inmueble.");
            return;
        }

        Propietario propietario = cmbPropietario.getValue();
        if (propietario == null) {
            mostrarAlerta("⚠ Seleccione un propietario.");
            return;
        }

        int numero, extra;
        try {
            numero = Integer.parseInt(numeroStr);
            extra = Integer.parseInt(extraStr);
        } catch (Exception e) {
            mostrarAlerta("⚠ Solo números válidos.");
            return;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaCompra = datepk1.getValue().format(formatter);

        Inmueble nuevo;

        if (radioApartamento.isSelected()) {
            nuevo = new Apartamento(numero, fechaCompra, true, propietario, extra);
        } else {
            nuevo = new Casa(numero, fechaCompra, true, propietario, extra);
        }

        try {
            String resultado = daoInmueble.create(nuevo);
            mostrarAlerta(resultado);

            if (resultado.startsWith("✔")) {
                limpiarFormCrear();
            }

        } catch (Exception e) {
            mostrarAlerta("Error al guardar: " + e.getMessage());
        }
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Resultado");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void limpiarFormCrear() {
        txtNumero2.clear();
        txtExtra.clear();
        datepk1.setValue(null);
        cmbPropietario.setValue(null);
        radioApartamento.setSelected(true);
    }

    private void validarSoloNumeros(TextField txt) {
        String texto = txt.getText().trim();

        if (!texto.isBlank()) {
            if (!texto.matches("\\d+")) {
                txt.setStyle("-fx-border-color: red;");
                mostrarAlerta("Solo números son permitidos!");
                txt.setText("");
                Platform.runLater(() -> txt.requestFocus());
            } else {
                txt.setStyle("");
            }
        } else {
            txt.setStyle("");
        }
    }
}