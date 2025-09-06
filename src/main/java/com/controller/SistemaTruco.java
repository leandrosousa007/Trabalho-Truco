package com.controller;

import com.model.Dupla;
import com.model.Partida;
import com.model.Jogador;
import com.exception.EntradaNaoNumericaException;
import com.exception.OpcaoInvalidaException;
import com.exception.RegraTrucoException;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

// Classe que controla o sistema de truco
public class SistemaTruco {
    private ArrayList<Jogador> jogadores = new ArrayList<>();
    private ArrayList<Dupla> duplas = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Cadastra dupla diretamente (PARA TESTES)
    public void cadastrarDupla(String nomeJogador1, String nomeJogador2) {
        Jogador j1 = new Jogador(nomeJogador1);
        Jogador j2 = new Jogador(nomeJogador2);

        jogadores.add(j1);
        jogadores.add(j2);

        String nomeDupla = nomeJogador1 + " & " + nomeJogador2;
        Dupla dupla = new Dupla(nomeDupla, j1, j2);

        duplas.add(dupla);

        System.out.println("Dupla cadastrada automaticamente: " + nomeDupla);
    }

    // Menu principal do sistema
    public void menu() {
        int opcao = -1;
        while (opcao != 0) {
            try {
                System.out.println("\n=== SISTEMA TRUCO ===");
                System.out.println("1 - Cadastrar jogador");
                System.out.println("2 - Cadastrar dupla");
                System.out.println("3 - Listar jogadores");
                System.out.println("4 - Listar duplas");
                System.out.println("5 - Iniciar partida");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");

                String input = sc.nextLine();
                if (!input.matches("\\d+")) { // Verifica se a entrada contém apenas dígitos
                    throw new EntradaNaoNumericaException("Opção deve ser um número.");
                }
                opcao = Integer.parseInt(input);

                switch (opcao) {
                    case 1:
                        cadastrarJogador();
                        break;
                    case 2:
                        cadastrarDupla();
                        break;
                    case 3:
                        listarJogadores();
                        break;
                    case 4:
                        listarDuplas();
                        break;
                    case 5:
                        iniciarJogo();
                        break;
                    case 0:
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (EntradaNaoNumericaException | OpcaoInvalidaException | RegraTrucoException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
            }
        }
    }

    // Metodos auxiliares para cadastrar jogadores
    private void cadastrarJogador() {
        System.out.print("Nome do jogador: ");
        String nome = sc.nextLine();
        jogadores.add(new Jogador(nome));
        System.out.println("Jogador cadastrado: " + nome);
    }

    //Metodo auxiliar para cadastrar duplas
    private void cadastrarDupla() throws RegraTrucoException, EntradaNaoNumericaException, OpcaoInvalidaException {
        if (jogadores.size() < 2) {
            throw new RegraTrucoException("Cadastre pelo menos 2 jogadores primeiro.");
        }//Somente 2 jogadores

        System.out.print("Nome da dupla: ");
        String nome = sc.nextLine();
        listarJogadores();

        //Jogador 1
        System.out.print("Número do jogador 1: ");
        int idx1 = getIndiceFromInput(jogadores.size());
        Jogador j1 = jogadores.get(idx1);

        //Jogador 2
        System.out.print("Número do jogador 2: ");
        int idx2 = getIndiceFromInput(jogadores.size());
        Jogador j2 = jogadores.get(idx2);

        //Verifica se é o mesmo jogador
        if (j1 == j2) {
            throw new RegraTrucoException("Não pode usar o mesmo jogador em uma dupla!");
        }

        duplas.add(new Dupla(nome, j1, j2));
        System.out.println("Dupla cadastrada: " + nome);
    }

    //Metodos auxiliares para listar jogadores
    private void listarJogadores() {
        System.out.println("\n--- Jogadores ---");
        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }
        for (int i = 0; i < jogadores.size(); i++) {
            System.out.println((i + 1) + " - " + jogadores.get(i).getNome());
        }
    }

    //Metodos auxiliares para listar duplas
    private void listarDuplas() {
        System.out.println("\n--- Duplas ---");
        if (duplas.isEmpty()) {
            System.out.println("Nenhuma dupla cadastrada.");
            return;
        }
        for (int i = 0; i < duplas.size(); i++) {
            Dupla d = duplas.get(i);
            System.out.println((i + 1) + " - " + d.getNome() +
                    " | Quedas jogadas: " + d.getQuedasJogadas() +
                    " | Quedas ganhas: " + d.getQuedasGanhas());
        }
    }

    //Metodo auxiliar para iniciar partida
    private void iniciarJogo() throws RegraTrucoException, EntradaNaoNumericaException, OpcaoInvalidaException {
        if (duplas.size() < 2) {
            throw new RegraTrucoException("Cadastre pelo menos 2 duplas antes de iniciar uma partida.");
        }
        listarDuplas();

        //Seleciona as dupla 1 para jogar
        System.out.print("Número da primeira dupla: ");
        int idx1 = getIndiceFromInput(duplas.size());
        Dupla d1 = duplas.get(idx1);

        //Seleciona as dupla 2 para jogar
        System.out.print("Número da segunda dupla: ");
        int idx2 = getIndiceFromInput(duplas.size());
        Dupla d2 = duplas.get(idx2);

        //Verifica se nao é a mesma dupla
        if (d1 == d2) {
            throw new RegraTrucoException("Não é possível jogar com a mesma dupla.");
        }

        //Inicia a partida
        Partida partida = new Partida(d1, d2, sc);
        partida.iniciar();
        System.out.println("Partida finalizada.");
    }

    // Metodo utilitário para ler e validar a entrada do usuário para seleção de listas
    private int getIndiceFromInput(int listSize) throws EntradaNaoNumericaException, OpcaoInvalidaException {
        String input = sc.nextLine();
        if (!input.matches("\\d+")) {
            throw new EntradaNaoNumericaException("Entrada deve ser um número.");
        }
        int escolha = Integer.parseInt(input);
        if (escolha < 1 || escolha > listSize) {
            throw new OpcaoInvalidaException("Número inválido. Escolha um da lista.");
        }
        return escolha - 1; // Retorna o índice baseado em 0
    }
}