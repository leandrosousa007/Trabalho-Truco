package com.model;

import com.exception.EntradaNaoNumericaException;
import com.exception.OpcaoInvalidaException;

import java.util.*;

//Classe que representa uma partida
public class Partida {
    private final Dupla dupla1;
    private final Dupla dupla2;
    private final Jogador jogador1D1;
    private final Jogador jogador2D1;
    private final Jogador jogador1D2;
    private final Jogador jogador2D2;
    private final Manilha manilha;
    private final Scanner sc;
    private final Historico historico;

    private int pontosDupla1 = 0;
    private int pontosDupla2 = 0;
    private int pontosRodada = 1;

    // Controlar como a mão terminou e evitar a dupla contagem de pontos
    private boolean maoTerminouPorFuga = false;

    //Construtor da classe Partida
    public Partida(Dupla dupla1, Dupla dupla2, Scanner sc) {
        this.dupla1 = dupla1;
        this.dupla2 = dupla2;
        this.jogador1D1 = dupla1.getJogador1();
        this.jogador2D1 = dupla1.getJogador2();
        this.jogador1D2 = dupla2.getJogador1();
        this.jogador2D2 = dupla2.getJogador2();
        this.manilha = new Manilha();
        this.sc = sc;
        this.historico = new Historico();
    }
    //s
    public void iniciar() {
        //Registra a queda para as duplas
        dupla1.registrarQuedaJogada();
        dupla2.registrarQuedaJogada();

        //Registra no historico
        System.out.println("=== Partida Iniciada ===");
        historico.registrarInicioPartida(dupla1, dupla2);

        Jogador pe = jogador1D1;//determina o primeiro jogador a jogar

        //Verifica os pontos e começa o game
        while (pontosDupla1 < 12 && pontosDupla2 < 12) {
            System.out.println("\n--- Nova Mão ---");
            System.out.println("Placar da QUEDA: " + dupla1.getNome() + " " + pontosDupla1 + " x " + pontosDupla2 + " " + dupla2.getNome());

            this.maoTerminouPorFuga = false;
            pontosRodada = 1; // Mão sempre começa valendo 1 ponto

            //Recomeça a distribuição de cartas
            manilha.resetar();
            manilha.embaralhar();
            List<Jogador> todosJogadores = Arrays.asList(jogador1D1, jogador2D1, jogador1D2, jogador2D2);
            for(Jogador j : todosJogadores) {
                distribuirCartas(j);
            }
            historico.registrarInicioMao(todosJogadores);

            // Exibe todas as cartas distribuídas no início da mão
            System.out.println("\n--- Cartas Distribuídas ---");
            System.out.println(jogador1D1.getNome() + " (" + dupla1.getNome() + "): " + jogador1D1.getMao());
            System.out.println(jogador2D1.getNome() + " (" + dupla1.getNome() + "): " + jogador2D1.getMao());
            System.out.println(jogador1D2.getNome() + " (" + dupla2.getNome() + "): " + jogador1D2.getMao());
            System.out.println(jogador2D2.getNome() + " (" + dupla2.getNome() + "): " + jogador2D2.getMao());
            System.out.println("--------------------------");

            int rodadasD1 = 0;
            int rodadasD2 = 0;

            while (rodadasD1 < 2 && rodadasD2 < 2 && !maoTerminouPorFuga) {
                System.out.println("\n--- Nova Rodada ---");
                Map<Jogador, String> cartasNaMesa = new LinkedHashMap<>();
                List<Jogador> ordem = definirOrdem(pe);

                for (Jogador jogador : ordem) {
                    if (maoTerminouPorFuga) {
                        break;
                    }

                    System.out.println("\n" + jogador.getNome() + ", sua mão: " + jogador.getMao());

                    // ALTERADO: Adicionado loop e try-catch para validação da chamada de truco
                    while (true) {
                        try {
                            System.out.print("Valor da mão: " + pontosRodada + " ponto(s). Deseja aumentar o truco? (s/n): ");
                            String pedido = sc.nextLine().toLowerCase();

                            if (pedido.equals("s")) {
                                if (!gerenciarTruco(jogador)) {
                                    // gerenciarTruco retorna false se a mão acabou por fuga
                                }
                                break; // Sai do loop de validação
                            } else if (pedido.equals("n")) {
                                break; // Sai do loop de validação
                            } else {
                                throw new OpcaoInvalidaException("Opção inválida. Responda apenas com 's' ou 'n'.");
                            }
                        } catch (OpcaoInvalidaException e) {
                            System.out.println("[ERRO] " + e.getMessage());
                        }
                    }

                    if (maoTerminouPorFuga) {
                        break;
                    }

                    // ALTERADO: Adicionado loop e try-catch para validação do "jogar no escuro"
                    boolean jogarNoEscuro = false;
                    while (true) {
                        try {
                            System.out.print("Deseja jogar no escuro (descartar a carta)? (s/n): ");
                            String escuroChoice = sc.nextLine().toLowerCase();
                            if (escuroChoice.equals("s")) {
                                jogarNoEscuro = true;
                                break; // Sai do loop de validação
                            } else if (escuroChoice.equals("n")) {
                                jogarNoEscuro = false;
                                break; // Sai do loop de validação
                            } else {
                                throw new OpcaoInvalidaException("Opção inválida. Responda apenas com 's' ou 'n'.");
                            }
                        } catch (OpcaoInvalidaException e) {
                            System.out.println("[ERRO] " + e.getMessage());
                        }
                    }


                    String cartaJogada = null;
                    while (cartaJogada == null) {
                        try {
                            System.out.print("Escolha a carta para jogar " + gerarOpcoesDeCartas(jogador) + ": ");
                            String input = sc.nextLine();
                            if (!input.matches("\\d+")) {
                                throw new EntradaNaoNumericaException("A escolha deve ser um número.");
                            }
                            int escolha = Integer.parseInt(input);
                            if (escolha < 0 || escolha >= jogador.getMao().size()) {
                                throw new OpcaoInvalidaException("Essa carta não existe. Tente novamente.");
                            }
                            cartaJogada = jogador.jogarCarta(escolha);
                        } catch (EntradaNaoNumericaException | OpcaoInvalidaException e) {
                            System.out.println("[ERRO] " + e.getMessage());
                        }
                    }

                    // Lógica de exibição e armazenamento da jogada
                    if (jogarNoEscuro) {
                        System.out.println(jogador.getNome() + " jogou no escuro (descartou a carta " + cartaJogada + ").");
                        historico.registrarJogada(jogador, "[Descarte]");
                        cartasNaMesa.put(jogador, Manilha.CARTA_DESCARTADA);
                    } else {
                        System.out.println(jogador.getNome() + " jogou " + cartaJogada);
                        historico.registrarJogada(jogador, cartaJogada);
                        cartasNaMesa.put(jogador, cartaJogada);
                    }
                }

                if (maoTerminouPorFuga) {
                    break;
                }

                if (cartasNaMesa.size() == 4) {
                    System.out.println("\n-- Cartas da Rodada --");
                    for(Map.Entry<Jogador, String> entry : cartasNaMesa.entrySet()) {
                        String cartaExibida = entry.getValue();
                        if (Manilha.CARTA_DESCARTADA.equals(cartaExibida)) {
                            cartaExibida = "[Descarte]";
                        }
                        System.out.println(entry.getKey().getNome() + ": " + cartaExibida);
                    }
                    System.out.println("----------------------");

                    Jogador vencedorRodada = determinarVencedor(cartasNaMesa);
                    System.out.println(">> " + vencedorRodada.getNome() + " venceu a rodada!");
                    historico.registrarVencedorRodada(vencedorRodada, cartasNaMesa);
                    pe = vencedorRodada;

                    if (getDupla(vencedorRodada) == dupla1) {
                        rodadasD1++;
                    } else {
                        rodadasD2++;
                    }

                    System.out.println("Placar da MÃO: " + dupla1.getNome() + " " + rodadasD1 + " x " + rodadasD2 + " " + dupla2.getNome());
                }
            }

            if (!this.maoTerminouPorFuga) {
                if (rodadasD1 >= 2) {
                    System.out.println(">>> " + dupla1.getNome() + " venceu a mão e recebe " + pontosRodada + " ponto(s)!");
                    historico.registrarVencedorMao(dupla1, pontosRodada);
                    adicionarPontos(dupla1, pontosRodada);
                } else if (rodadasD2 >= 2) {
                    System.out.println(">>> " + dupla2.getNome() + " venceu a mão e recebe " + pontosRodada + " ponto(s)!");
                    historico.registrarVencedorMao(dupla2, pontosRodada);
                    adicionarPontos(dupla2, pontosRodada);
                }
            }
        } // Fim do while (pontosDupla1 < 12 && pontosDupla2 < 12)

        //Verifica se ja há um vencedor da partida
        if(pontosDupla1 >= 12){
            System.out.println("\n>>> " + dupla1.getNome() + " venceu a partida!");
            dupla1.registrarQuedaGanha();//Registra a queda da dupla
            historico.registrarFimDePartida(dupla1);//Registra o fim da partida
        } else {
            System.out.println("\n>>> " + dupla2.getNome() + " venceu a partida!");
            dupla2.registrarQuedaGanha();
            historico.registrarFimDePartida(dupla2);
        }
    }


    private String gerarOpcoesDeCartas(Jogador jogador) {
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < jogador.getMao().size(); i++) {
            sb.append(i);
            if (i < jogador.getMao().size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    //Metodo que distribui as cartas para os jogadores
    private void distribuirCartas(Jogador jogador) {
        List<String> cartas = manilha.distribuirCartas();
        jogador.receberCartas(cartas);
    }

    //Metodo que define a ordem de jogada dos jogadores
    private List<Jogador> definirOrdem(Jogador pe) {
        List<Jogador> ordem = new ArrayList<>(Arrays.asList(jogador1D1, jogador1D2, jogador2D1, jogador2D2));
        if (pe != null) {
            while (!ordem.get(0).equals(pe)) {
                Collections.rotate(ordem, -1);
            }
        }
        return ordem;
    }

    //Determina o vencedor da rodada
    private Jogador determinarVencedor(Map<Jogador, String> cartasNaMesa) {
        Jogador vencedor = null;
        String melhorCarta = null;
        for (Map.Entry<Jogador, String> e : cartasNaMesa.entrySet()) {
            Jogador jogador = e.getKey();
            String carta = e.getValue();
            if (melhorCarta == null || manilha.getForca(carta) < manilha.getForca(melhorCarta)) { // Assumindo que menor valor de força é melhor
                melhorCarta = carta;
                vencedor = jogador;
            }
        }
        return vencedor;
    }

    //Metodo que gerencia o truco
    private boolean gerenciarTruco(Jogador solicitante) {
        Dupla duplaSolicitante = getDupla(solicitante);
        Dupla duplaAdversaria = getDuplaAdversaria(solicitante);

        // Mapeia o valor atual para o próximo valor e o nome da aposta
        Map<Integer, Integer> proximoValor = Map.of(1, 3, 3, 6, 6, 9, 9, 12);
        Map<Integer, String> nomeAposta = Map.of(1, "TRUCO", 3, "SEIS", 6, "NOVE", 9, "DOZE");

        if (!proximoValor.containsKey(pontosRodada)) {
            System.out.println("A aposta já está no valor máximo (12)!");
            return true; // Continua a mão normalmente
        }

        int pontosAtuais = (duplaSolicitante == dupla1) ? pontosDupla1 : pontosDupla2;
        if (pontosAtuais == 11) {
            System.out.println("\n!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            System.out.println("[REGRA MÃO DE 11] " + duplaSolicitante.getNome() + " pediu TRUCO com 11 pontos!");
            System.out.println("Por infringir a regra, a dupla " + duplaAdversaria.getNome() + " venceu a partida!");
            System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");

            // Define a pontuação do adversário como 12 para encerrar o jogo.
            if (duplaAdversaria == dupla1) {
                pontosDupla1 = 12;
            } else {
                pontosDupla2 = 12;
            }

            // Sinaliza que a mão terminou para que o laço principal da partida pare.
            this.maoTerminouPorFuga = true;
            return false; // Retorna false para indicar que a mão não deve continuar.
        }

        int valorAposta = proximoValor.get(pontosRodada);
        String aposta = nomeAposta.get(pontosRodada);

        // ALTERADO: Adicionado loop e try-catch para validação da resposta ao truco
        while (true) {
            try {
                System.out.print("--- " + solicitante.getNome() + " pediu " + aposta + "! ---\n" + duplaAdversaria.getNome() + ", vocês aceitam? (s/n): ");
                String resposta = sc.nextLine().toLowerCase();

                if (resposta.equals("n")) { // Correram
                    System.out.println(duplaAdversaria.getNome() + " correu! " + duplaSolicitante.getNome() + " ganha " + pontosRodada + " ponto(s).");
                    adicionarPontos(duplaSolicitante, pontosRodada);
                    historico.registrarVencedorMao(duplaSolicitante, pontosRodada);
                    this.maoTerminouPorFuga = true;
                    return false; // Mão acabou
                } else if (resposta.equals("s")) { // Aceitaram
                    System.out.println(duplaAdversaria.getNome() + " aceitou! A mão agora vale " + valorAposta + " pontos.");
                    pontosRodada = valorAposta;
                    return true; // Mão continua
                } else {
                    throw new OpcaoInvalidaException("Opção inválida. Responda apenas com 's' ou 'n'.");
                }
            } catch (OpcaoInvalidaException e) {
                System.out.println("[ERRO] " + e.getMessage());
            }
        }
    }

    //Metodo que retorna a dupla de um jogador
    private Dupla getDupla(Jogador jogador) {
        if (jogador1D1.equals(jogador) || jogador2D1.equals(jogador)) {
            return dupla1;
        }
        return dupla2;
    }

    //Retorna a Dupla adversaria de um jogador
    private Dupla getDuplaAdversaria(Jogador jogador) {
        return getDupla(jogador) == dupla1 ? dupla2 : dupla1;
    }

    //Adiciona pontos na dupla
    private void adicionarPontos(Dupla dupla, int pontos) {
        if (dupla == dupla1) {
            pontosDupla1 += pontos;
        } else {
            pontosDupla2 += pontos;
        }
        System.out.println("Placar da QUEDA: " + dupla1.getNome() + " " + pontosDupla1 + " x " + pontosDupla2 + " " + dupla2.getNome());
        historico.registrarPlacar(pontosDupla1, pontosDupla2);
    }
}