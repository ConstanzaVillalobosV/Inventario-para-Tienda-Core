package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos;

    //Inicializa arraylist
    public TiendaElectronica() {
        listaDeProductos = new ArrayList<>();
    }

    // Método para agregar un producto al inventario
    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
    }

    // Método para mostrar todos los productos disponibles
    public void mostrarProductos() {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
            System.out.println("----------------------------------");
        }
    }

    // Método para buscar un producto por su nombre
    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) { // Se hace la comparacion de nombres
                return producto; //Devuelve el producto
            }
        }
        return null;
    }

    // Método para realizar ventas
    public void realizarVenta(String nombre) {
        // Buscar el producto por su nombre
        ProductoElectrodomestico producto = buscarProducto(nombre);
        // Verifica si el producto existe
        if (producto != null) {
            // Ve si hay stock
            if (producto.getCantidadDisponible() > 0) {
                // Reduce en 1 por la venta
                int nuevaCantidad = producto.getCantidadDisponible() - 1;
                producto.setCantidadDisponible(nuevaCantidad);
                System.out.println("Venta realizada. Quedan " + nuevaCantidad + " unidades.");
            } else {
                // Si no hay stock
                System.out.println("Producto agotado");
            }
        } else {
            // Si no se encontró el producto
            System.out.println("Producto no encontrado");
        }
    }

}
