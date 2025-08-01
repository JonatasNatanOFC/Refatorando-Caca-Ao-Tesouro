package com.example;

public class Armadilha implements ElementoTabuleiro {
    @Override
    public int interagir() {
        return -2;
    }

    @Override
    public String simbolo() {
        return "💣 Armadilha";
    }

    @Override
    public TipoElemento getTipo() {
        return TipoElemento.ARMADILHA;
    }
}
