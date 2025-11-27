package view;

import javax.swing.*;
import java.awt.*;
import model.Tarefa;
import model.DadosFake;

public class Func1View extends JFrame {
    private JTextField txtTitulo;
    private JTextArea txtDescricao;

    public Func1View() {
        setTitle("Criar Tarefa");
        setSize(400,300);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel painel = new JPanel(new BorderLayout(8,8));
        painel.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx=0; c.gridy=0;
        form.add(new JLabel("Título:"), c);
        c.gridx=1;
        txtTitulo = new JTextField(20);
        form.add(txtTitulo, c);

        c.gridx=0; c.gridy=1;
        form.add(new JLabel("Descrição:"), c);
        c.gridx=1;
        txtDescricao = new JTextArea(6,20);
        form.add(new JScrollPane(txtDescricao), c);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvar());
        JPanel south = new JPanel();
        south.add(btnSalvar);

        painel.add(form, BorderLayout.CENTER);
        painel.add(south, BorderLayout.SOUTH);

        add(painel);
    }

    private void salvar() {
        String t = txtTitulo.getText().trim();
        String d = txtDescricao.getText().trim();
        if (t.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Título obrigatório");
            return;
        }
        Tarefa tarefa = new Tarefa(t, d);
        DadosFake.adicionarTarefa(tarefa);
        JOptionPane.showMessageDialog(this, "Tarefa salva (em memória)");
        txtTitulo.setText("");
        txtDescricao.setText("");
    }
}
