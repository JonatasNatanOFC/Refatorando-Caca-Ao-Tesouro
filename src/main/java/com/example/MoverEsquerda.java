package com.example;

public class MoverEsquerda implements ComandoMovimento {
    @Override
    public Posicao mover(Posicao atual, int tamanhoTabuleiro) {
        int novoY = Math.max(0, atual.getY() - 1);
        return new Posicao(atual.getX(), novoY);
    }
}
