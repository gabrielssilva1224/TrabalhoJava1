package model;

public class Tarefa {
    private static int contador = 1;
    private int id;
    private String titulo;
    private String descricao;

    public Tarefa(String titulo, String descricao) {
        this.id = contador++;
        this.titulo = titulo;
        this.descricao = descricao;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}
