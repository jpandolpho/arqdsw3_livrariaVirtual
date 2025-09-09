package br.edu.ifsp.arqdsw3.livrariaVirtual.model;

public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private int quantidade;

    public Livro() {
    }

    public Livro(String titulo, String autor, int anoPublicacao, int quantidade) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.quantidade = quantidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
