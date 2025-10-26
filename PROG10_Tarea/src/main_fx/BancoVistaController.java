/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package main_fx;

import cuentas.CuentaBancaria;
import banco.Banco;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.List;

/**
 * FXML Controller class
 *
 * @author lainm
 */
public class BancoVistaController {

    @FXML private TableView<CuentaBancaria> tablaCuentas;
    @FXML private TableColumn<CuentaBancaria, String> colTipo;
    @FXML private TableColumn<CuentaBancaria, String> colNombre;
    @FXML private TableColumn<CuentaBancaria, String> colDni;
    @FXML private TableColumn<CuentaBancaria, Double> colSaldo;
    @FXML private Button btnRetirar;
    @FXML private TextField txtCantidad;


    // Creamos el banco 
    private Banco banco = new Banco("ES", "1234", "4321");
    
    // Método que se llama al pulsar el botón "Retirar"
    @FXML
    private void retirarSaldo() {
        CuentaBancaria seleccionada = tablaCuentas.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarAlerta("Debes seleccionar una cuenta.");
            return;
        }

        String texto = txtCantidad.getText();

        double cantidad;
        try {
            cantidad = Double.parseDouble(texto);
            if (cantidad <= 0) {
                mostrarAlerta("La cantidad debe ser mayor que cero.");
                return;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Introduce una cantidad válida.");
            return;
        }

        // Intentamos retirar la cantidad con el IBAN de la cuenta
        boolean retirada = banco.retiradaCuenta(seleccionada.getIban(), cantidad);

        if (!retirada) {
            mostrarAlerta("No se ha podido retirar la cantidad.");
        } else {
            // Refrescar la tabla
            tablaCuentas.refresh();
            // Limpia el campo de entrada
            txtCantidad.clear();
        }
    }
    
    
    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    
    // Método que usa el Main para guardar al cerrar.
    public Banco getBanco() {
        return banco;
    }



    @FXML
    public void initialize() {
        // 1. Cargar las cuentas desde el fichero
        banco.cargarCuentasDesdeFichero();

        // 2. Configurar columnas
        colTipo.setCellValueFactory(data ->
            new SimpleStringProperty(data.getValue().getClass().getSimpleName()));

        colNombre.setCellValueFactory(data ->
            new SimpleStringProperty(
                data.getValue().getTitular().getNombre() + " " +
                data.getValue().getTitular().getApellidos()));

        colDni.setCellValueFactory(data ->
            new SimpleStringProperty(data.getValue().getTitular().getDni()));

        colSaldo.setCellValueFactory(data ->
            new SimpleDoubleProperty(data.getValue().getSaldo()).asObject());

        // 3. Crear lista de cuentas a partir de IBANs
        List<CuentaBancaria> lista = new ArrayList<>();
        for (String iban : banco.listarIbans()) {
            CuentaBancaria cuenta = banco.obtenerCuenta(iban);
            if (cuenta != null) {
                lista.add(cuenta);
            }
        }

        // 4. Cargar la lista en la tabla
        tablaCuentas.setItems(FXCollections.observableArrayList(lista));
        
        // 5. Conectamos el botón al método retirarSaldo
        btnRetirar.setOnAction(e -> retirarSaldo());

    }
}
