package com.example;

import java.util.ArrayList;

public class Carrito {

    // lista de productos
    private ArrayList<Producto> productos;

    // constructor
    public Carrito() {
        productos = new ArrayList<>();
    }

    // agregar un producto al carrito
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    // calcular el total
    public double total() {
        double suma = 0;

        for (Producto p : productos) {
            suma += p.getPrecio();
        }

        return suma;
    }

    // listar los productos
    public void listar() {
        for (Producto p : productos) {
            System.out.println(p.mostrarProducto());
            System.out.println("------------------------");
        }
    }
}