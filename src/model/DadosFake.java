package model;

import java.util.ArrayList;
import java.util.List;

public class DadosFake {
    private static final List<Tarefa> tarefas = new ArrayList<>();

    static {
        // Dados iniciais para teste
        tarefas.add(new Tarefa("Comprar material", "Comprar canetas e cadernos"));
        tarefas.add(new Tarefa("Estudar POO", "Revisar conceitos e praticar exercícios"));
    }

    public static List<Tarefa> listarTarefas() {
        return new ArrayList<>(tarefas);
    }

    public static void adicionarTarefa(Tarefa t) {
        tarefas.add(t);
    }

    public static Tarefa buscarPorId(int id) {
        for (Tarefa t : tarefas) {
            if (t.getId() == id) return t;
        }
        return null;
    }

    public static void editarTarefa(int id, String novoTitulo, String novaDesc) {
        Tarefa t = buscarPorId(id);
        if (t != null) {
            t.setTitulo(novoTitulo);
            t.setDescricao(novaDesc);
        }
    }

    public static void removerTarefa(int id) {
        Tarefa alvo = null;
        for (Tarefa t : tarefas) {
            if (t.getId() == id) { alvo = t; break; }
        }
        if (alvo != null) tarefas.remove(alvo);
    }

    // exemplo simples de validação (não usada por padrão)
    public static boolean validarUsuario(String u, String s) {
        return "admin".equals(u) && "123".equals(s);
    }
}
