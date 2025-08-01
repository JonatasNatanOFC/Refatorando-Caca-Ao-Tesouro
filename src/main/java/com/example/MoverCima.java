package com.example;

public class MoverCima implements ComandoMovimento {
    @Override
    public Posicao mover(Posicao atual, int tamanhoTabuleiro) {
        int novoX = Math.max(0, atual.getX() - 1);
        return new Posicao(novoX, atual.getY());
    }
}
