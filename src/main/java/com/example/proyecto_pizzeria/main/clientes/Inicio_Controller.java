package com.example.proyecto_pizzeria.main.clientes;

import com.example.proyecto_pizzeria.DrawerCli_Controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Inicio_Controller {

    @FXML
    AnchorPane anchor;

    public void mostrarCarta(ActionEvent actionEvent) {
        cargarVista("/com/example/proyecto_pizzeria/clientes/carta.fxml");
    }

    public void cargarVista(String ruta) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            anchor.getChildren().clear();

            anchor.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void mostrarPedidos(ActionEvent actionEvent) {
        cargarVista("/com/example/proyecto_pizzeria/clientes/pedidos.fxml");
    }

    public void mostrarPerfil(ActionEvent actionEvent) {

        cargarVista("/com/example/proyecto_pizzeria/clientes/perfil.fxml");
    }
}
