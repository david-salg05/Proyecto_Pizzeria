package com.example.proyecto_pizzeria.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Pedido {

    private int id;
    private String cliente;
    private String fecha;
    private String pizzas;
    private String estado;
    private String nombrePizza;
    private String precio;

    public Pedido(String fecha, String nombrePizza, String precio, String estado) {
        this.fecha = fecha;
        this.nombrePizza = nombrePizza;
        this.precio = precio;
        this.estado = estado;
    }

    public Pedido(int id, String cliente, String fecha, String pizzas, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.fecha = fecha;
        this.pizzas = pizzas;
        this.estado = estado;
    }
}
