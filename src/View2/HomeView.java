package view;

import javax.swing.*;
import java.awt.*;
import controller.NavegacaoController;

public class HomeView extends JFrame {
    public HomeView() {
        setTitle("Home - Sistema POO");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel painel = new JPanel(new BorderLayout(10,10));
        painel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        JLabel titulo = new JLabel("Menu Principal");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        painel.add(titulo, BorderLayout.NORTH);

        JPanel botoes = new JPanel(new GridLayout(4,1,10,10));
        JButton btn1 = new JButton("Criar Tarefa");
        JButton btn2 = new JButton("Listar Tarefas");
        JButton btn3 = new JButton("Editar Tarefa");
        JButton btn4 = new JButton("Excluir Tarefa");

        NavegacaoController nav = new NavegacaoController();

        btn1.addActionListener(e -> nav.abrirFunc1());
        btn2.addActionListener(e -> nav.abrirFunc2());
        btn3.addActionListener(e -> nav.abrirFunc3());
        btn4.addActionListener(e -> nav.abrirFunc4());

        botoes.add(btn1);
        botoes.add(btn2);
        botoes.add(btn3);
        botoes.add(btn4);

        painel.add(botoes, BorderLayout.CENTER);

        add(painel);
    }
}
