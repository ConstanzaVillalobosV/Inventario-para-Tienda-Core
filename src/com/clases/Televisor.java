package com.clases;

public class Televisor extends ProductoElectrodomestico { // extends hace que herede la clase ProductoElectrodomestico
    // Atributos
    private double tamanoPantalla;
    private String resolucion;

    // constructor para inicializar los atributos de la clase Televisor
    public Televisor(String nombre, int precio, int cantidadDisponible, double tamanoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible); // aqui estoy llamando los atributos de productos
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion() { //sobrescribi el metodo y llame a los atributos usando get
        System.out.println("Nombre: " + getNombre() + " Precio: " + getPrecio() + " Cantidad disponible: " + getCantidadDisponible());
        System.out.println("Tamano de pantalla: " + tamanoPantalla + " pulgadas Resolucion: " + resolucion);
    }

}
