package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico { //Heredoa la clase ProductoElectrodomestico
    // Atributos
    private String marca;
    private double memoriaRAM;
    private String numeroSerie;

    // constructor para inicializar los atributos de la clase Televisor
    public ComputadoraPortatil(String nombre, int precio, int cantidadDisponible, String marca, double memoriaRAM, String numeroSerie) {
        super(nombre, precio, cantidadDisponible); // aqui estoy llamando los atributos de productos
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }

    @Override
    public void mostrarInformacion() { //sobrescribi el metodo y llame a los atributos usando get
        System.out.println("Nombre: " + getNombre() + " Precio: " + getPrecio() + " Cantidad disponible: " + getCantidadDisponible());
        System.out.println("Marca: " + marca + " Memoria RAM: " + memoriaRAM + " Numero de serie: " + numeroSerie);
    }
    
}
