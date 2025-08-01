package com.example;

public class MoverBaixo implements ComandoMovimento {
    @Override
    public Posicao mover(Posicao atual, int tamanhoTabuleiro) {
        int novoX = Math.min(tamanhoTabuleiro - 1, atual.getX() + 1);
        return new Posicao(novoX, atual.getY());
    }
}
