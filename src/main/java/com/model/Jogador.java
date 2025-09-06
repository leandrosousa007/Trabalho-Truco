package com.model;

import java.util.ArrayList;
import java.util.List;

//Classe que representa um jogador
//Cada Jogador tem um nome e um mao
public class Jogador {
    private String nome;
    private List<String> mao;

    //Inicializa o nome do jogador e a mao vazia
    public Jogador(String nome) {
        this.nome = nome;
        this.mao = new ArrayList<>();
    }

    //Retorna o nome do jogador
    public String getNome() {
        return nome;
    }

    //Retorna a mao do jogador
    public List<String> getMao() {
        return mao;
    }

    //Adiciona uma carta na mao do jogador
    public void adicionarCarta(String carta) {
        mao.add(carta);
    }

    //Recebe uma lista de cartas na mao do jogador
    public void receberCartas(List<String> cartas) {
        mao.clear();
        mao.addAll(cartas);
    }

    //Remove uma carta da mao do jogador
    public String jogarCarta(int indice) {
        if (indice >= 0 && indice < mao.size()) {
            return mao.remove(indice);
        }
        return null;
    }
}
