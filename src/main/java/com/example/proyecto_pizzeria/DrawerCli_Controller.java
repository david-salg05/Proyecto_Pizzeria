package com.example.proyecto_pizzeria;

import com.example.proyecto_pizzeria.main.clientes.Inicio_Controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class DrawerCli_Controller {

    @FXML
    Button inicio, carta, pedidos, perfil;

    @FXML
    private StackPane contenedorContenido;

    @FXML
    public void initialize() {


        cargarVista("/com/example/proyecto_pizzeria/clientes/inicio.fxml");

    }

    //Funcion que carga la vista de la ruta que le pasemos
    public void cargarVista(String ruta) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            contenedorContenido.getChildren().clear();

            contenedorContenido.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Funcion que muestra la ventana de inicio
    public void mostrarInicio(ActionEvent actionEvent) {
        cargarVista("/com/example/proyecto_pizzeria/clientes/inicio.fxml");
    }

    //FUncion que muestra la ventana de la carta
    public void mostrarCarta(ActionEvent actionEvent) {
        cargarVista("/com/example/proyecto_pizzeria/clientes/carta.fxml");
    }

    //Funcion que muestra la ventana de los pedidos
    public void mostrarPedidos(ActionEvent actionEvent) {
        cargarVista("/com/example/proyecto_pizzeria/clientes/pedidos.fxml");
    }

    //Funcion que muestra la ventana del perfil del cliente
    public void mostrarPerfil(ActionEvent actionEvent) {
        cargarVista("/com/example/proyecto_pizzeria/clientes/perfil.fxml");
    }

    //Funcion que vuelve a la ventana de login
    public void cerrarSesion(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();

        stage.setTitle("Bella Pizza");
        stage.setScene(scene);
        stage.show();
    }
}
