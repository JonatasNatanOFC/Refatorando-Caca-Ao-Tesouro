package com.example;

import java.util.HashSet;
import java.util.Set;

public class Jogador {
    private final String nome;
    private int pontos;
    private int movimentos;
    private Posicao posicao;
    private Set<Posicao> posicoesVisitadas;

    public Jogador(String nome, int xInicial, int yInicial) {
        this.nome = nome;
        this.posicao = new Posicao(xInicial, yInicial);
        this.pontos = 0;
        this.movimentos = 0;
        this.posicoesVisitadas = new HashSet<>();
        this.posicoesVisitadas.add(this.posicao);
    }

    public String getNome() {
        return nome;
    }

    public int getPontos() {
        return pontos;
    }

    public int getMovimentos() {
        return movimentos;
    }

    public Posicao getPosicao() {
        return posicao;
    }

    public boolean jaVisitou(Posicao pos) {
        return posicoesVisitadas.contains(pos);
    }

    public void adicionarPontos(int valor) {
        pontos += valor;
    }

    public void incrementarMovimentos() {
        movimentos++;
    }

    public boolean moverPara(Posicao novaPosicao) {
        if (jaVisitou(novaPosicao)) {
            System.out.println("⚠️ Você já esteve nesta posição " + novaPosicao);
            return false;
        }
        posicao = novaPosicao;
        posicoesVisitadas.add(novaPosicao);
        incrementarMovimentos();
        return true;
    }
}
