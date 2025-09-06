package com.model;

// Classe que representa o historico de partidas
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Historico {
    private PrintWriter gravador;
    private static final SimpleDateFormat FORMATADOR_DATA = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");

    // O construtor cria um arquivo de log com nome único baseado na data e hora
    public Historico() {
        try {
            String nomeArquivo = "partida_" + FORMATADOR_DATA.format(new Date()) + ".txt";
            FileWriter fileWriter = new FileWriter(nomeArquivo);
            this.gravador = new PrintWriter(fileWriter, true); // true para auto-flush
            System.out.println("Arquivo da partida será salvo em: " + nomeArquivo);
        } catch (IOException e) {
            System.err.println("Erro ao criar arquivo da partida: " + e.getMessage());
        }
    }

    //Registra o inicio da partida
    public void registrarInicioPartida(Dupla d1, Dupla d2) {
        log("=================================================");
        log("INÍCIO DA PARTIDA");
        log("Data: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()));
        log("Dupla 1: " + d1.getNome());
        log("Dupla 2: " + d2.getNome());
        log("=================================================");
    }

    //Registra as cartas que os jogadores receberam
    public void registrarInicioMao(List<Jogador> jogadores) {
        log("\n--- [NOVA MÃO] ---");
        for (Jogador jogador : jogadores) {
            log(jogador.getNome() + " recebeu as cartas: " + jogador.getMao());
        }
    }

    //Registra a jogada de um jogador
    public void registrarJogada(Jogador jogador, String carta) {
        log(jogador.getNome() + " jogou a carta [" + carta + "]");
    }

    //Registra o pedido de truco de um jogador
    public void registrarPedidoTruco(Jogador jogador, int valor) {
        log("!!! " + jogador.getNome() + " pediu TRUCO valendo " + valor + " pontos!");
    }

    //Registra o aceite de truco de uma dupla
    public void registrarAceiteTruco(Dupla dupla) {
        log(">>> A dupla " + dupla.getNome() + " ACEITOU o truco.");
    }

    //Registra a fuga de truco de uma dupla
    public void registrarFugaTruco(Dupla dupla) {
        log("<<< A dupla " + dupla.getNome() + " CORREU do truco.");
    }

    //Registra o vencedor da rodada
    public void registrarVencedorRodada(Jogador jogador, Map<Jogador, String> cartasNaMesa) {
        log("Cartas na mesa: " + cartasNaMesa.values());
        log(">> " + jogador.getNome() + " venceu a rodada.");
    }

    //Registra o vencedor da mao
    public void registrarVencedorMao(Dupla dupla, int pontosGanhos) {
        log(">>>> " + dupla.getNome() + " venceu a mão e ganhou " + pontosGanhos + " ponto(s).");
    }

    //Registra o placar da dupla
    public void registrarPlacar(int pontosD1, int pontosD2) {
        log("PLACAR ATUAL: " + pontosD1 + " x " + pontosD2);
    }

    //Registra o fim da partida
    public void registrarFimDePartida(Dupla vencedora) {
        log("\n=================================================");
        log("FIM DE PARTIDA");
        log("VENCEDOR: " + vencedora.getNome());
        log("=================================================");
        fechar();
    }

    // Metodo privado para escrever no arquivo
    private void log(String mensagem) {
        if (gravador != null) {
            gravador.println(mensagem);
        }
    }

    // Fecha o gravador de arquivo
    private void fechar() {
        if (gravador != null) {
            gravador.close();
        }
    }
}