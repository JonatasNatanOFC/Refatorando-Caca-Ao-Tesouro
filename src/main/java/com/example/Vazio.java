package com.example;

public class Vazio implements ElementoTabuleiro {
    @Override
    public int interagir() {
        return 0;
    }

    @Override
    public String simbolo() {
        return "⬜ Vazio";
    }

    @Override
    public TipoElemento getTipo() {
        return TipoElemento.VAZIO;
    }
}
