package com.controller;

public class Main {
    public static void main(String[] args) {
        SistemaTruco sistema = new SistemaTruco();

        // Cadastra automático as duplas
        sistema.cadastrarDupla("Leandro", "Mateus");
        sistema.cadastrarDupla("Alexsandro", "Fenille");

        // Abre o menu
        sistema.menu();
    }
}


