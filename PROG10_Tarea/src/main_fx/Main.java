/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package main_fx;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import javafx.fxml.FXMLLoader;

import banco.Banco;

/**
 *
 * @author lainm
 */
public class Main extends Application {
    
    // Guardamos referencia al controlador para poder acceder al banco
    private BancoVistaController controlador;
    
    @Override
    public void start(Stage primaryStage) throws Exception {
        
        // Cargamos el archivo FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("bancoVista.fxml"));
        Parent root = loader.load();
        // Obtenemos el controlador de ese FXML
        controlador = loader.getController();

        Scene scene = new Scene(root);
        primaryStage.setTitle("Gestión de Cuentas Bancarias");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Al cerrar la ventana, guardar las cuentas
        primaryStage.setOnCloseRequest(event -> {
            controlador.getBanco().guardarCuentasEnFichero();
        });
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
