package com.example.tekumaid.model;

public class MoBo extends Producto{
    private String chipset;

    public MoBo() {
    }

    public MoBo(int id, String nombre, String marca, int precio, int stock,String chipset) {
        super(id, nombre, marca, precio, stock);
        this.chipset = chipset;
    }

    public String getChipset() {
        return chipset;
    }

    public void setChipset(String chipset) {
        this.chipset = chipset;
    }

    @Override
    public String obtenerDetalle() {
        return getNombre() + " " + getMarca() + " - Chipset " + chipset;
    }

    @Override
    public String getTipo() {
        return "MoBo";
    }
}
