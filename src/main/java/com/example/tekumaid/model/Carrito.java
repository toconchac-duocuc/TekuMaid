package com.example.tekumaid.model;

public class Carrito {
    private Producto producto;
    private int cantidad;

    public Carrito(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getSubtotal() {
        return producto.calcularSubtotal(cantidad);
    }
}
