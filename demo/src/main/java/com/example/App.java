package com.example;

public class App {

    public static void main(String[] args) {

        // crear productos con constructor parametrizado
        Producto p1 = new Producto("Headset HyperX Cloud II", 320000, 8);
        Producto p2 = new Producto("Mouse Logitech G203", 85000, 15);

        // crear producto con constructor vacio y setters
        Producto p3 = new Producto();
        p3.setNombre("Mousepad XL RGB");
        p3.setPrecio(45000);
        p3.setStock(20);

        // vender productos
        p1.vender(3);
        p2.vender(20);
        p3.vender(5);

        // crear carrito y agregar productos
        Carrito carrito = new Carrito();

        carrito.agregarProducto(p1);
        carrito.agregarProducto(p2);
        carrito.agregarProducto(p3);

        // mostrar productos en el carrito
        System.out.println("\nPRODUCTOS EN EL CARRITO:");
        carrito.listar();

        // mostrar total
        System.out.println("Total a pagar: $" + carrito.total());
    }
}