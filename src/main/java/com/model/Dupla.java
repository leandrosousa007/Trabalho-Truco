package com.model;

//Representa uma dupla de jogadores
public class Dupla {
    private String nome;//Nome da dupla
    private Jogador jogador1;//Jogador 1 da dupla
    private Jogador jogador2;//Jogador 2 da dupla
    private int quedasJogadas;
    private int quedasGanhas;

    //Inicializa da dupla
    public Dupla(String nome, Jogador jogador1, Jogador jogador2) {
        this.nome = nome;
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
    }

    //Retorna o nome da dupla
    public String getNome() {

        return nome;
    }

    //Retorna o jogador 1 da dupla
    public Jogador getJogador1() {

        return jogador1;
    }

    //Retorna o jogador 2 da dupla
    public Jogador getJogador2() {

        return jogador2;
    }

    //Registra uma queda na dupla
    public void registrarQuedaJogada() {

        quedasJogadas++;
    }

    //Registra uma queda ganha na dupla
    public void registrarQuedaGanha() {

        quedasGanhas++;
    }

    //Retorna as quedas jogadas da dupla
    public int getQuedasJogadas() {

        return quedasJogadas;
    }

    //Retorna as quedas ganhas da dupla
    public int getQuedasGanhas() {

        return quedasGanhas;
    }


}
