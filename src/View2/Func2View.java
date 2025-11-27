package view;

import javax.swing.*;
import java.awt.*;
import model.DadosFake;
import model.Tarefa;

public class Func2View extends JFrame {
    private DefaultListModel<String> listModel;

    public Func2View() {
        setTitle("Listar Tarefas");
        setSize(420,320);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel painel = new JPanel(new BorderLayout(8,8));
        painel.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        listModel = new DefaultListModel<>();
        JList<String> lista = new JList<>(listModel);
        atualizarLista();

        painel.add(new JScrollPane(lista), BorderLayout.CENTER);

        JButton btnAtualizar = new JButton("Atualizar");
        btnAtualizar.addActionListener(e -> atualizarLista());
        painel.add(btnAtualizar, BorderLayout.SOUTH);

        add(painel);
    }

    private void atualizarLista() {
        listModel.clear();
        java.util.List<Tarefa> tarefas = DadosFake.listarTarefas();
        if (tarefas.isEmpty()) {
            listModel.addElement("Nenhuma tarefa encontrada.");
        } else {
            for (Tarefa t : tarefas) {
                listModel.addElement(t.getId() + " - " + t.getTitulo());
            }
        }
    }
}
