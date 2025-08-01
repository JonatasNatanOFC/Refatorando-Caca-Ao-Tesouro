package com.example;

public class ConsoleObserver implements JogoObserver {
    @Override
    public void onPontuacaoMudou(int novaPontuacao) {
        System.out.println("[Observer] Pontuação atual: " + novaPontuacao);
    }

    @Override
    public void onFimDeJogo(int pontuacaoFinal) {
        System.out.println("[Observer] Fim de jogo! Pontuação final: " + pontuacaoFinal);
    }
}
