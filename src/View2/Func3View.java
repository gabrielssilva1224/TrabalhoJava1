package view;

import javax.swing.*;
import java.awt.*;
import model.DadosFake;
import model.Tarefa;

public class Func3View extends JFrame {
    private JComboBox<String> cbTarefas;
    private JTextField txtTitulo;
    private JTextArea txtDescricao;

    public Func3View() {
        setTitle("Editar Tarefa");
        setSize(450,350);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx=0; c.gridy=0;
        painel.add(new JLabel("Selecione tarefa:"), c);
        c.gridx=1;
        cbTarefas = new JComboBox<>();
        painel.add(cbTarefas, c);

        c.gridy++;
        c.gridx=0;
        painel.add(new JLabel("Título:"), c);
        c.gridx=1;
        txtTitulo = new JTextField(20);
        painel.add(txtTitulo, c);

        c.gridy++;
        c.gridx=0;
        painel.add(new JLabel("Descrição:"), c);
        c.gridx=1;
        txtDescricao = new JTextArea(6,20);
        painel.add(new JScrollPane(txtDescricao), c);

        JButton btnCarregar = new JButton("Carregar");
        btnCarregar.addActionListener(e -> carregar());
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvar());

        JPanel btns = new JPanel();
        btns.add(btnCarregar);
        btns.add(btnSalvar);

        c.gridy++;
        painel.add(btns, c);

        add(painel);
        atualizarCombo();
    }

    private void atualizarCombo() {
        cbTarefas.removeAllItems();
        for (Tarefa t : DadosFake.listarTarefas()) {
            cbTarefas.addItem(t.getId() + " - " + t.getTitulo());
        }
    }

    private void carregar() {
        if (cbTarefas.getItemCount() == 0) { JOptionPane.showMessageDialog(this,"Nenhuma tarefa"); return;}
        String sel = (String) cbTarefas.getSelectedItem();
        if (sel == null) return;
        int id = Integer.parseInt(sel.split(" - ")[0]);
        Tarefa t = DadosFake.buscarPorId(id);
        if (t != null) {
            txtTitulo.setText(t.getTitulo());
            txtDescricao.setText(t.getDescricao());
        }
    }

    private void salvar() {
        String sel = (String) cbTarefas.getSelectedItem();
        if (sel == null) { JOptionPane.showMessageDialog(this,"Selecione uma tarefa"); return; }
        int id = Integer.parseInt(sel.split(" - ")[0]);
        String novoTitulo = txtTitulo.getText().trim();
        String novaDesc = txtDescricao.getText().trim();
        if (novoTitulo.isEmpty()) { JOptionPane.showMessageDialog(this,"Título obrigatório"); return; }
        DadosFake.editarTarefa(id, novoTitulo, novaDesc);
        JOptionPane.showMessageDialog(this, "Tarefa atualizada (em memória)");
        atualizarCombo();
    }
}
