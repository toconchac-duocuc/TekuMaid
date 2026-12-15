package com.example.tekumaid.model;

public abstract class Producto implements Vendible, Detalle{
    private int id;
    private String nombre, marca;
    private int precio, stock;

    public abstract String getTipo();

    public Producto() {
    }

    public Producto(int id, String nombre, String marca, int precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public boolean hayStock(int cantidad) {
        return stock >= cantidad;
    }

    @Override
    public int calcularSubtotal(int cantidad) {
        return precio * cantidad;
    }


}
