/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 * Classe que representa um Livro no sistema
 *
 * @author Rwbe
 */
public class Livro {
    // atributos básicos
    private String titulo;
    private String autor;
    private String isbn;
    private int anoPublicacao;
    private boolean disponivel;
    
    // Construtor vazio
    public Livro() {
        this.disponivel = true; // Por padrão, livros cadastrados estão disponíveis
    }
    
    // Construtor completo
    public Livro(String titulo, String autor, String isbn, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
    }
    
    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public void setAutor(String autor) {
        this.autor = autor;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public int getAnoPublicacao() {
        return anoPublicacao;
    }
    
    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
    
    public boolean isDisponivel() {
        return disponivel;
    }
    
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
    
    // Método auxiliar para emprestar o livro
    public void emprestar() {
        if (disponivel) {
            this.disponivel = false;
            System.out.println("Livro '" + titulo + "' emprestado com sucesso!");
        } else {
            System.out.println("Livro '" + titulo + "' nao esta disponivel.");
        }
    }
    
    // Método auxiliar para devolver o livro
    public void devolver() {
        this.disponivel = true;
        System.out.println("Livro '" + titulo + "' devolvido com sucesso!");
    }
    
    @Override
    public String toString() {
        return "Livro: " + titulo + " | Autor: " + autor + 
               " | ISBN: " + isbn + " | Ano: " + anoPublicacao + 
               " | Disponivel: " + (disponivel ? "Sim" : "Nao");
    }
}
