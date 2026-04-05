package com.example;

public class Producto {

    // atributos
    private String nombre;
    private double precio;
    private int stock;

    // constructor vacio
    public Producto() {
    }

    // constructor con parametros
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    // setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("el precio no puede ser 0 o negativo");
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("el stock no puede ser negativo");
        }
    }

    // metodo para vender
    public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("la cantidad no es valida");
        } else if (cantidad > stock) {
            System.out.println("no hay suficiente stock");
        } else {
            stock -= cantidad;
            System.out.println("se vendieron " + cantidad + " unidad(es) de " + nombre);
        }
    }

    // mostrar info del producto
    public String mostrarProducto() {
        return "Producto: " + nombre +
               "\nPrecio: $" + precio +
               "\nStock: " + stock;
    }
}