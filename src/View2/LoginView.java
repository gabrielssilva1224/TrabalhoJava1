package view;

import javax.swing.*;
import java.awt.*;
import controller.NavegacaoController;

public class LoginView extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    public LoginView() {
        setTitle("Login - Sistema POO");
        setSize(360, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel painel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("Login");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        painel.add(lblTitulo, c);

        c.gridwidth = 1;
        c.gridy++;

        c.gridx = 0; c.gridy = 1;
        painel.add(new JLabel("Usuário:"), c);
        c.gridx = 1;
        txtUsuario = new JTextField(15);
        painel.add(txtUsuario, c);

        c.gridx = 0; c.gridy = 2;
        painel.add(new JLabel("Senha:"), c);
        c.gridx = 1;
        txtSenha = new JPasswordField(15);
        painel.add(txtSenha, c);

        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.addActionListener(e -> doEntrar());
        painel.add(btnEntrar, c);

        add(painel);
    }

    private void doEntrar() {
        // Aceitamos qualquer entrada (requisito: sem BD). Se quiser validar, ver model.DadosFake.validarUsuario
        new NavegacaoController().abrirHome();
        dispose();
    }
}
