package com.view;

import com.model.Dupla;
import com.model.Jogador;
import com.model.Partida;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Scanner;

public class TrucoGUI extends JFrame {

    // Listas para armazenar os dados em memória
    private ArrayList<Jogador> jogadores;
    private ArrayList<Dupla> duplas;

    // --- Componentes da Interface Gráfica ---

    // Painel de Jogadores
    private JTextField nomeJogadorField;
    private JButton adicionarJogadorButton;

    // Painel de Duplas
    private JTextField nomeDuplaField;
    private JComboBox<String> jogador1ComboBox;
    private JComboBox<String> jogador2ComboBox;
    private JButton criarDuplaButton;

    // Tabela de Visualização de Duplas
    private JTable duplasTable;
    private DefaultTableModel tableModel;

    // Painel de Ações
    private JButton iniciarPartidaButton;
    private JButton atualizarPlacarButton;

    public TrucoGUI() {
        // Inicialização das listas
        jogadores = new ArrayList<>();
        duplas = new ArrayList<>();

        // --- Configuração da Janela Principal ---
        setTitle("Gerenciador de Partidas de Truco");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centralizar na tela
        setLayout(new BorderLayout(10, 10));

        // --- Criação dos Painéis ---

        // 1. Painel para adicionar jogadores (Norte)
        JPanel playerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        playerPanel.setBorder(BorderFactory.createTitledBorder("Adicionar Jogador"));
        playerPanel.add(new JLabel("Nome:"));
        nomeJogadorField = new JTextField(20);
        playerPanel.add(nomeJogadorField);
        adicionarJogadorButton = new JButton("Adicionar Jogador");
        playerPanel.add(adicionarJogadorButton);

        // 2. Painel para criar duplas (Oeste)
        JPanel teamPanel = new JPanel();
        teamPanel.setLayout(new BoxLayout(teamPanel, BoxLayout.Y_AXIS));
        teamPanel.setBorder(BorderFactory.createTitledBorder("Criar Dupla"));

        // Campos para nome da dupla e seleção de jogadores
        nomeDuplaField = new JTextField(15);
        jogador1ComboBox = new JComboBox<>();
        jogador2ComboBox = new JComboBox<>();
        criarDuplaButton = new JButton("Criar Dupla");

        // Adicionando componentes com labels
        teamPanel.add(createFieldPanel(new JLabel("Nome da Dupla:"), nomeDuplaField));
        teamPanel.add(createFieldPanel(new JLabel("Jogador 1:"), jogador1ComboBox));
        teamPanel.add(createFieldPanel(new JLabel("Jogador 2:"), jogador2ComboBox));
        teamPanel.add(criarDuplaButton);

        // 3. Painel com a tabela de duplas (Centro)
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Duplas Cadastradas"));
        String[] colunas = {"Nome da Dupla", "Quedas Jogadas", "Quedas Ganhas"};
        tableModel = new DefaultTableModel(colunas, 0);
        duplasTable = new JTable(tableModel);
        tablePanel.add(new JScrollPane(duplasTable), BorderLayout.CENTER);

        // 4. Painel de ações (Sul)
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        iniciarPartidaButton = new JButton("Iniciar Partida entre Duplas Selecionadas");
        atualizarPlacarButton = new JButton("Atualizar Placar");
        actionPanel.add(iniciarPartidaButton);
        actionPanel.add(atualizarPlacarButton);

        // --- Adicionando painéis à janela principal ---
        add(playerPanel, BorderLayout.NORTH);
        add(teamPanel, BorderLayout.WEST);
        add(tablePanel, BorderLayout.CENTER);
        add(actionPanel, BorderLayout.SOUTH);



        // Botão para adicionar jogador
        adicionarJogadorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nomeJogador = nomeJogadorField.getText().trim();
                if (!nomeJogador.isEmpty()) {
                    jogadores.add(new Jogador(nomeJogador));
                    atualizarComboBoxJogadores();
                    nomeJogadorField.setText("");
                    JOptionPane.showMessageDialog(null, "Jogador '" + nomeJogador + "' adicionado!");
                } else {
                    JOptionPane.showMessageDialog(null, "O nome do jogador não pode ser vazio.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Botão para criar dupla
        criarDuplaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nomeDupla = nomeDuplaField.getText().trim();
                String nomeJogador1 = (String) jogador1ComboBox.getSelectedItem();
                String nomeJogador2 = (String) jogador2ComboBox.getSelectedItem();

                if (nomeDupla.isEmpty() || nomeJogador1 == null || nomeJogador2 == null) {
                    JOptionPane.showMessageDialog(null, "Preencha todos os campos para criar a dupla.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (nomeJogador1.equals(nomeJogador2)) {
                    JOptionPane.showMessageDialog(null, "Os jogadores da dupla devem ser diferentes.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Jogador j1 = encontrarJogadorPorNome(nomeJogador1);
                Jogador j2 = encontrarJogadorPorNome(nomeJogador2);

                if (j1 != null && j2 != null) {
                    duplas.add(new Dupla(nomeDupla, j1, j2));
                    atualizarTabelaDuplas();
                    nomeDuplaField.setText("");
                    JOptionPane.showMessageDialog(null, "Dupla '" + nomeDupla + "' criada com sucesso!");
                }
            }
        });

        // Botão para iniciar a partida
        iniciarPartidaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int[] selectedRows = duplasTable.getSelectedRows();

                if (selectedRows.length != 2) {
                    JOptionPane.showMessageDialog(null, "Por favor, selecione exatamente DUAS duplas na tabela para iniciar a partida.", "Erro de Seleção", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Dupla d1 = duplas.get(selectedRows[0]);
                Dupla d2 = duplas.get(selectedRows[1]);

                JOptionPane.showMessageDialog(null, "Partida entre '" + d1.getNome() + "' e '" + d2.getNome() + "' vai começar.\nO jogo acontecerá no console.", "Iniciando Partida", JOptionPane.INFORMATION_MESSAGE);

                // Roda a partida em uma nova thread para não travar a GUI
                new Thread(() -> {
                    Partida partida = new Partida(d1, d2, new Scanner(System.in));
                    partida.iniciar();

                    // Após o fim da partida, atualiza a tabela na thread da GUI
                    SwingUtilities.invokeLater(() -> {
                        atualizarTabelaDuplas();
                        JOptionPane.showMessageDialog(null, "Partida finalizada! Placar atualizado.", "Fim de Jogo", JOptionPane.INFORMATION_MESSAGE);
                    });
                }).start();
            }
        });

        // Botão para forçar a atualização da tabela
        atualizarPlacarButton.addActionListener(e -> atualizarTabelaDuplas());
    }

    // Metodo auxiliar para criar um painel de campo formatado
    private JPanel createFieldPanel(JLabel label, JComponent component) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        label.setPreferredSize(new Dimension(100, 20));
        panel.add(label);
        panel.add(component);
        return panel;
    }

    // Atualiza as ComboBox com a lista de jogadores cadastrados
    private void atualizarComboBoxJogadores() {
        jogador1ComboBox.removeAllItems();
        jogador2ComboBox.removeAllItems();
        for (Jogador j : jogadores) {
            jogador1ComboBox.addItem(j.getNome());
            jogador2ComboBox.addItem(j.getNome());
        }
    }

    // Atualiza a tabela com a lista de duplas e suas estatísticas
    private void atualizarTabelaDuplas() {
        // Limpa a tabela
        tableModel.setRowCount(0);

        // Adiciona os dados das duplas
        for (Dupla d : duplas) {
            Object[] row = {
                    d.getNome(),
                    d.getQuedasJogadas(),
                    d.getQuedasGanhas()
            };
            tableModel.addRow(row);
        }
    }

    // Encontra um objeto Jogador pelo seu nome
    private Jogador encontrarJogadorPorNome(String nome) {
        for (Jogador j : jogadores) {
            if (j.getNome().equals(nome)) {
                return j;
            }
        }
        return null;
    }

    // Metodo main para tornar a classe executável
    public static void main(String[] args) {
        // Garante que a GUI seja criada na Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TrucoGUI().setVisible(true);
            }
        });
    }
}