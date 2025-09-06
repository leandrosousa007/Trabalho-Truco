package com.model;

import java.util.*;

// Classe que representa a manilha de cartas
public class Manilha {
    private List<String> baralho;
    private final List<String> ordemForca;

    public static final String CARTA_DESCARTADA = "CARTA_DESCARTADA";

    // Criando o baralho
    public Manilha() {
        baralho = new ArrayList<>();

        // Apenas as cartas usadas nesse truco
        String[] cartasValidas = {
                "4♣",   // Zap
                "7♥",   // Sete de Copas
                "A♠",   // Ás de Espadas
                "7♦",   // Sete de Ouros
                "3♠", "3♥", "3♦", "3♣",
                "2♠", "2♥", "2♦", "2♣",
                "A♥", "A♦", "A♣",
                "K♠", "K♥", "K♦", "K♣",
                "Q♠", "Q♥", "Q♦", "Q♣",
                "J♠", "J♥", "J♦", "J♣"
        };

        baralho.addAll(Arrays.asList(cartasValidas));

        // Ordem de força (da mais forte -> mais fraca)
        ordemForca = Arrays.asList(
                "4♣",   // Zap
                "7♥",
                "A♠",
                "7♦",
                "3♠", "3♥", "3♦", "3♣",
                "2♠", "2♥", "2♦", "2♣",
                "A♥", "A♦", "A♣",
                "K♠", "K♥", "K♦", "K♣",
                "Q♠", "Q♥", "Q♦", "Q♣",
                "J♠", "J♥", "J♦", "J♣"
        );
    }

    // Embaralhar as cartas
    public void embaralhar() {

        Collections.shuffle(baralho);
    }

    // Distribui 3 cartas para um jogador
    public List<String> distribuirCartas() {
        List<String> mao = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            if (!baralho.isEmpty()) {
                mao.add(baralho.remove(0));
            }
        }
        return mao;
    }

    // Retorna a força de uma carta (quanto menor o índice, mais forte)
    public int getForca(String carta) {
        if (CARTA_DESCARTADA.equals(carta)) {
            return Integer.MAX_VALUE; // Retorna o maior valor possível, indicando a carta mais fraca
        }
        int forca = ordemForca.indexOf(carta);
        // Se a carta não for encontrada (improvável), trate-a como fraca
        return forca == -1 ? Integer.MAX_VALUE : forca;
    }

    // Reinicia o baralho para nova partida
    public void resetar() {
        baralho.clear();
        String[] cartasValidas = {
                "4♣", "7♥", "A♠", "7♦",
                "3♠", "3♥", "3♦", "3♣",
                "2♠", "2♥", "2♦", "2♣",
                "A♥", "A♦", "A♣",
                "K♠", "K♥", "K♦", "K♣",
                "Q♠", "Q♥", "Q♦", "Q♣",
                "J♠", "J♥", "J♦", "J♣"
        };
        baralho.addAll(Arrays.asList(cartasValidas));
    }
}
