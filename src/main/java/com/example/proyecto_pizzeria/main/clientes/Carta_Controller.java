
package com.example.proyecto_pizzeria.main.clientes;

import com.example.proyecto_pizzeria.DAO.UsuarioDAO;
import com.example.proyecto_pizzeria.entity.Producto;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;

public class Carta_Controller {

    @FXML
    private VBox contenedorProductos;

    @FXML
    private ScrollPane scroll;

    @FXML
    public void initialize() throws SQLException {

        scroll.setFitToWidth(true);

        ArrayList<Producto> listaProductos = UsuarioDAO.devolverProductosCarta();

        int contador = 0;
        HBox fila = null;

        for (Producto p : listaProductos) {

            // Creamos una fila nueva cada dos productos
            if (contador % 2 == 0) {

                fila = new HBox();
                fila.setSpacing(20);
                fila.setAlignment(Pos.CENTER);
                fila.setMaxWidth(Double.MAX_VALUE);

                contenedorProductos.getChildren().add(fila);
            }

            // Creamos la caja de cada producto
            VBox cajaProducto = new VBox();

            cajaProducto.setAlignment(Pos.CENTER);
            cajaProducto.setSpacing(10);
            cajaProducto.setMaxWidth(Double.MAX_VALUE);

            // Nombre de la pizza
            Label lblNombre = new Label(p.getNombre());

            // Cargamos la imagen desde resources/imagenes
            URL ruta = getClass().getResource("/imagenes/" + p.getImagen());

            if (ruta != null) {

                Image imagen = new Image(ruta.toExternalForm());

                ImageView imgProducto = new ImageView(imagen);

                imgProducto.setFitWidth(150);
                imgProducto.setFitHeight(150);
                imgProducto.setPreserveRatio(true);

                cajaProducto.getChildren().addAll(lblNombre, imgProducto);

            } else {

                System.out.println("No se encuentra la imagen: " + p.getImagen());

                cajaProducto.getChildren().add(lblNombre);
            }

            // Estilo de la caja
            cajaProducto.getStyleClass().add("cajaProducto");

            // Permitimos que las cajas ocupen el espacio disponible
            HBox.setHgrow(cajaProducto, Priority.ALWAYS);

            fila.getChildren().add(cajaProducto);

            contador++;
        }
    }
}
