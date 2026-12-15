package com.example.tekumaid.model;

public class CPU extends Producto {
    private String socket;

    public CPU() {
    }

    public CPU(int id, String nombre, String marca, int precio, int stock, String socket) {
        super(id, nombre, marca, precio, stock);
        this.socket = socket;
    }

    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
    }

    @Override
    public String obtenerDetalle() {
        return getNombre() + " " + getMarca() + " - Socket " + socket;
    }

    @Override
    public String getTipo() {
        return "CPU";
    }
}
