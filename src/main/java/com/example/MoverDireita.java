package com.example;

public class MoverDireita implements ComandoMovimento {
    @Override
    public Posicao mover(Posicao atual, int tamanhoTabuleiro) {
        int novoY = Math.min(tamanhoTabuleiro - 1, atual.getY() + 1);
        return new Posicao(atual.getX(), novoY);
    }
}
