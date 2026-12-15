package com.example.tekumaid.model;

public class RAM extends Producto{
    private int gb;

    public RAM() {
    }

    public RAM(int id, String nombre, String marca, int precio, int stock, int gb) {
        super(id, nombre, marca, precio, stock);
        this.gb = gb;
    }

    public int getGb() {
        return gb;
    }

    public void setGb(int gb) {
        this.gb = gb;
    }

    @Override
    public String obtenerDetalle() {
        return getNombre() + " " + getMarca() + " - " + gb + " GB";
    }

    @Override
    public String getTipo() {
        return "RAM";
    }
}
