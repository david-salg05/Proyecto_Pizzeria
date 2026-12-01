package com.example.proyecto_pizzeria.main.clientes;

import com.example.proyecto_pizzeria.DAO.UsuarioDAO;
import com.example.proyecto_pizzeria.Login_Controller;
import com.example.proyecto_pizzeria.entity.Pedido;
import com.example.proyecto_pizzeria.entity.Usuario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class Pedidos_Controller {
    @FXML
    private TableView<Pedido> tablaPedidos;

    @FXML
    private TableColumn<Pedido, String> fecha;

    @FXML
    private TableColumn<Pedido, String> pizza;

    @FXML
    private TableColumn<Pedido, String> precio;

    @FXML
    private TableColumn<Pedido, String> estado;

    @FXML
    public void initialize() {

        Usuario us = Login_Controller.usuarioActual;

        fecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        pizza.setCellValueFactory(new PropertyValueFactory<>("nombrePizza"));
        precio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        estado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        try {
            tablaPedidos.setItems(FXCollections.observableArrayList(UsuarioDAO.devolverPedidosCliente(us)));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
