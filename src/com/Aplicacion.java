package com;

import com.clases.*; //Importe de clases del paquete clases

public class Aplicacion {
    public static void main(String[] args) {
        //Creación de instancia de la tienda
        TiendaElectronica tienda = new TiendaElectronica();
        //Creación de instancia de Televisor
        Televisor tv1 = new Televisor("Televisor Samsung Crystal UHD", 420000, 10, 55, "4K");
        Televisor tv2 = new Televisor("Televisor Sony Bravia XR", 720000, 4, 65, "8");
        //Creación de instancia de Computadora
        ComputadoraPortatil pc1 = new ComputadoraPortatil("Notebook Asus VivoBook", 520000, 6, "Asus", 16, "10001");
        ComputadoraPortatil pc2 = new ComputadoraPortatil("Notebook HP Pavilion", 480000, 5, "HP", 12, "10002");
        ComputadoraPortatil pc3 = new ComputadoraPortatil("MacBook Air M1", 890000, 1, "Apple", 8, "10003");
        //Se agregan los productos a la tienda
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(pc1);
        tienda.agregarProducto(pc2);
        tienda.agregarProducto(pc3);

        // Muestra inventario inicial de los productos
        System.out.println("=== INVENTARIO INICIAL ===");
        tienda.mostrarProductos();

        // Se realizan las ventas
        System.out.println("=== REALIZANDO VENTAS ===");
        tienda.realizarVenta("Televisor Samsung Crystal UHD");
        tienda.realizarVenta("Notebook HP Pavilion");
        tienda.realizarVenta("MacBook Air m1");
        tienda.realizarVenta("MacBook Air m1");
        tienda.realizarVenta("MacBook Air");
        System.out.println("=== VENTAS REALIZADAS ===");
        System.out.println("----------------------------------");

        // Muestra inventario final de los productos
        System.out.println("=== INVENTARIO ACTUALIZADO ===");
        tienda.mostrarProductos();

    }
    
}
