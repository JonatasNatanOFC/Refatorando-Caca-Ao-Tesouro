package com.example;

public class ElementoFactory {
    public static ElementoTabuleiro criar(TipoElemento tipo) {
        return switch (tipo) {
            case VAZIO -> new Vazio();
            case TESOURO -> new Tesouro();
            case ARMADILHA -> new Armadilha();
        };
    }
}
