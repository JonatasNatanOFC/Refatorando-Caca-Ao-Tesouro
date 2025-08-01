package com.example;

import java.util.*;

public class GameEngine {
    private final int TAM = 6;
    private ElementoTabuleiro[][] tabuleiro;
    private Map<String, ComandoMovimento> comandos;
    private List<JogoObserver> observers;
    private Jogador jogador;
    private Scanner scanner;
    private int tesourosRestantes;

    public GameEngine() {
        this.tabuleiro = new ElementoTabuleiro[TAM][TAM];
        this.comandos = new HashMap<>();
        this.observers = new ArrayList<>();
        this.jogador = new Jogador("Jogador", 0, 0);
        this.scanner = ScannerSingleton.getInstance();

        inicializarTabuleiro();
        inicializarComandos();
        observers.add(new ConsoleObserver());
    }

    public void iniciar() {
        System.out.println("🎯 Bem-vindo ao Caça ao Tesouro!");

        while (jogador.getMovimentos() < 10 && tesourosRestantes > 0) {
            System.out.println("\nVocê está na posição " + jogador.getPosicao());

            Posicao pos = jogador.getPosicao();
            ElementoTabuleiro elemento = tabuleiro[pos.getX()][pos.getY()];

            
            if (!jogador.jaVisitou(pos) && jogador.getMovimentos() != 0) {
                System.out.println("⚠️ Você já esteve aqui.");
            } else {
                int pontos = elemento.interagir();
                jogador.adicionarPontos(pontos);
                if (elemento.getTipo() == TipoElemento.TESOURO) {
                    tesourosRestantes--;
                }
                System.out.println("Você encontrou: " + elemento.simbolo() + " (Pontos: " + pontos + ")");
                observers.forEach(o -> o.onPontuacaoMudou(jogador.getPontos()));
            }

            System.out.println("Pontos atuais: " + jogador.getPontos());
            System.out.print("Mover (W/A/S/D): ");
            String move = scanner.nextLine().toUpperCase();

            ComandoMovimento comando = comandos.get(move);
            if (comando != null) {
                Posicao novaPos = comando.mover(jogador.getPosicao(), TAM);
                if (jogador.moverPara(novaPos)) {
                    
                }
            } else {
                System.out.println("Movimento inválido.");
            }
        }

        encerrarJogo();
    }

    private void inicializarTabuleiro() {
        for (int i = 0; i < TAM; i++)
            for (int j = 0; j < TAM; j++)
                tabuleiro[i][j] = ElementoFactory.criar(TipoElemento.VAZIO);

        posicionarElemento(TipoElemento.TESOURO, 3);
        posicionarElemento(TipoElemento.ARMADILHA, 3);

        tesourosRestantes = 3;
    }

    private void posicionarElemento(TipoElemento tipo, int quantidade) {
        Random rand = new Random();
        int colocados = 0;
        while (colocados < quantidade) {
            int i = rand.nextInt(TAM);
            int j = rand.nextInt(TAM);
            if (tabuleiro[i][j] instanceof Vazio && (i != 0 || j != 0)) { 
                tabuleiro[i][j] = ElementoFactory.criar(tipo);
                colocados++;
            }
        }
    }

    private void inicializarComandos() {
        comandos.put("W", new MoverCima());
        comandos.put("S", new MoverBaixo());
        comandos.put("A", new MoverEsquerda());
        comandos.put("D", new MoverDireita());
    }

    private void encerrarJogo() {
        System.out.println("\n🎮 Fim de jogo!");
        System.out.println("Pontuação final: " + jogador.getPontos());
        System.out.println("Tesouros restantes: " + tesourosRestantes);
        observers.forEach(o -> o.onFimDeJogo(jogador.getPontos()));
    }
}
