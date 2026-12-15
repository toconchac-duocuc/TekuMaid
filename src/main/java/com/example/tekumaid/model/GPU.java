package com.example.tekumaid.model;

public class GPU extends Producto{
    private int vram;

    public GPU() {
    }

    public GPU(int id, String nombre, String marca, int precio, int stock, int vram) {
        super(id, nombre, marca, precio, stock);
        this.vram = vram;
    }

    public int getVram() {
        return vram;
    }

    public void setVram(int vram) {
        this.vram = vram;
    }

    @Override
    public String obtenerDetalle() {
        return getNombre() + " " + getMarca() + " - " + vram + " GB VRAM";
    }

    @Override
    public String getTipo() {
        return "GPU";
    }
}
