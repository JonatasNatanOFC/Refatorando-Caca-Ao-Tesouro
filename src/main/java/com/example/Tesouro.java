package com.example;

public class Tesouro implements ElementoTabuleiro {
    @Override
    public int interagir() {
        return 3; 
    }

    @Override
    public String simbolo() {
        return "💰 Tesouro";
    }

    @Override
    public TipoElemento getTipo() {
        return TipoElemento.TESOURO;
    }
}
