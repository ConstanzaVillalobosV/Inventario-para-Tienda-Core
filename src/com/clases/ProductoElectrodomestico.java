package com.clases;


public class ProductoElectrodomestico {
    //Atributos
    private String nombre; //El nombre del producto
    private int precio; //El precio del producto
    private int cantidadDisponible; //cantidad disponible en el inventario

    //Constructores
    public ProductoElectrodomestico(String nombre, int precio, int cantidadDisponible) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }
    //constructor que inicializa
    public ProductoElectrodomestico(String nombre, int precio) {
        this(nombre, precio, 0);
    }

    //getters y setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getPrecio() {
        return precio;
    }
    public void setPrecio(int precio) {
        this.precio = precio;
    }
    public int getCantidadDisponible() {
        return cantidadDisponible;
    }
    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    //metodo para mostrar info
    public void mostrarInformacion(){ //esta vacio por lo que no va a devolver nada, este metodo no hace nada solo imprime informacion
        System.out.println("Nombre: "+ nombre + " Precio: " + precio + "Cantidad disponible: " + cantidadDisponible);
    }

}
