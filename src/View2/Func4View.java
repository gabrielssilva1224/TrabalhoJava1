package view;

import javax.swing.*;
import java.awt.*;
import model.DadosFake;
import model.Tarefa;

public class Func4View extends JFrame {
    private JComboBox<String> cbTarefas;

    public Func4View() {
        setTitle("Excluir Tarefa");
        setSize(380,220);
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

        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.addActionListener(e -> excluir());

        c.gridy=1; c.gridx=0; c.gridwidth=2;
        painel.add(btnExcluir, c);

        add(painel);
        atualizarCombo();
    }

    private void atualizarCombo() {
        cbTarefas.removeAllItems();
        for (Tarefa t : DadosFake.listarTarefas()) {
            cbTarefas.addItem(t.getId() + " - " + t.getTitulo());
        }
    }

    private void excluir() {
        if (cbTarefas.getItemCount() == 0) { JOptionPane.showMessageDialog(this,"Nenhuma tarefa"); return;}
        String sel = (String) cbTarefas.getSelectedItem();
        int id = Integer.parseInt(sel.split(" - ")[0]);
        int resp = JOptionPane.showConfirmDialog(this, "Excluir tarefa " + id + " ?", "Confirma", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) {
            DadosFake.removerTarefa(id);
            JOptionPane.showMessageDialog(this, "Tarefa removida (em memória)");
            atualizarCombo();
        }
    }
}
