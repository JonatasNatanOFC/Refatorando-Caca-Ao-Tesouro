package com.example;

public interface JogoObserver {
    void onPontuacaoMudou(int novaPontuacao);

    void onFimDeJogo(int pontuacaoFinal);
}
