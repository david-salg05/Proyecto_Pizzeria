
package com.example.proyecto_pizzeria.main.clientes;

import com.example.proyecto_pizzeria.DAO.UsuarioDAO;
import com.example.proyecto_pizzeria.Login_Controller;
import com.example.proyecto_pizzeria.entity.Producto;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;

public class Carta_Controller {

    @FXML
    private VBox contenedorPrincipal;

    @FXML
    private VBox contenedorProductos;

    @FXML
    private ScrollPane scroll;

    @FXML
    public void initialize() {

        contenedorPrincipal.parentProperty().addListener((obs, anterior, nuevo) -> {
            if (nuevo instanceof AnchorPane) {
                AnchorPane.setTopAnchor(contenedorPrincipal, 0.0);
                AnchorPane.setBottomAnchor(contenedorPrincipal, 0.0);
                AnchorPane.setLeftAnchor(contenedorPrincipal, 0.0);
                AnchorPane.setRightAnchor(contenedorPrincipal, 0.0);
            }
        });

        scroll.setFitToWidth(true);
        VBox.setVgrow(scroll, Priority.ALWAYS);

        cargarProductos();
    }

    private void cargarProductos() {

        try {
            ArrayList<Producto> listaProductos = UsuarioDAO.devolverProductosCarta();

            GridPane grid = new GridPane();

            grid.setHgap(25);
            grid.setVgap(25);
            grid.setAlignment(Pos.TOP_CENTER);
            grid.prefWidthProperty().bind(scroll.widthProperty().subtract(60));

            for (int i = 0; i < 3; i++) {
                ColumnConstraints columna = new ColumnConstraints();
                columna.setPercentWidth(33.33);
                columna.setHgrow(Priority.ALWAYS);
                columna.setMinWidth(0);
                grid.getColumnConstraints().add(columna);
            }

            int columna = 0;
            int fila = 0;

            for (Producto p : listaProductos) {

                grid.add(crearTarjeta(p), columna, fila);

                columna++;

                if (columna == 3) {
                    columna = 0;
                    fila++;
                }
            }

            contenedorProductos.getChildren().clear();
            contenedorProductos.getChildren().add(grid);

        } catch (SQLException e) {
            e.printStackTrace();
            mostrarError("No se pudieron cargar las pizzas.");
        }
    }

    private VBox crearTarjeta(Producto p) {

        VBox tarjeta = new VBox(12);
        tarjeta.setAlignment(Pos.CENTER);
        tarjeta.setPadding(new Insets(15));
        tarjeta.setPrefHeight(320);
        tarjeta.setMaxWidth(Double.MAX_VALUE);
        tarjeta.setMinWidth(0);
        tarjeta.getStyleClass().add("tarjeta-pizza");

        Label nombre = new Label(p.getNombre());
        nombre.getStyleClass().add("nombre-pizza");

        ImageView imagen = new ImageView();
        imagen.setFitWidth(190);
        imagen.setFitHeight(145);
        imagen.setPreserveRatio(true);

        URL ruta = getClass().getResource("/imagenes/" + p.getImagen());

        if (ruta != null) {
            Image img = new Image(ruta.toExternalForm());

            if (!img.isError()) {
                imagen.setImage(img);
            } else {
                System.out.println("Error al cargar: " + p.getImagen());
            }
        } else {
            System.out.println("No se encuentra: " + p.getImagen());
        }

        Label precio = new Label(
                String.format(new Locale("es", "ES"), "%.2f €", p.getPrecio())
        );
        precio.getStyleClass().add("precio-pizza");

        Button comprar = new Button("Comprar");
        comprar.setPrefWidth(160);
        comprar.setPrefHeight(40);
        comprar.getStyleClass().add("boton-comprar");

        comprar.setOnAction(event -> confirmarCompra(p));

        tarjeta.getChildren().addAll(imagen, nombre, precio, comprar);

        return tarjeta;
    }

    private void confirmarCompra(Producto p) {

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Bella Pizza");
        alerta.setHeaderText("¿Confirmas tu pedido?");
        alerta.setContentText(
                "¿Quieres comprar la pizza " + p.getNombre() +
                        " por " + p.getPrecio() + " €?"
        );

        alerta.showAndWait().ifPresent(respuesta -> {

            if (respuesta == javafx.scene.control.ButtonType.OK) {

                try {
                    int idUsuario = Login_Controller.usuarioActual.getId();

                    UsuarioDAO.insertarPedido(idUsuario, p);

                    Alert informacion = new Alert(Alert.AlertType.INFORMATION);
                    informacion.setTitle("Bella Pizza");
                    informacion.setHeaderText("¡Pedido realizado!");
                    informacion.setContentText(
                            "Tu pedido de " + p.getNombre() +
                                    " se ha registrado correctamente.\n" +
                                    "Estado: Pendiente"
                    );
                    informacion.showAndWait();

                } catch (SQLException e) {
                    e.printStackTrace();
                    mostrarError("No se ha podido guardar tu pedido en la base de datos.");
                }
            }
        });
    }

    private void mostrarError(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Bella Pizza");
        alerta.setHeaderText("Error");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
