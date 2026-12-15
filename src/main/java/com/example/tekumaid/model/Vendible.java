package com.example.tekumaid.model;

public interface Vendible {
    boolean hayStock(int cantidad);
    int calcularSubtotal(int cantidad);
}
