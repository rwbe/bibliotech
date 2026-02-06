/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * Classe que representa um Empréstimo no sistema
 * @author Rwbe
 */
public class Emprestimo {
    // Atributos básicos
    private Livro livro;
    private Usuario usuario;
    private Date dataEmprestimo;
    private Date dataPrevistaDevolucao;
    private String status; // "Ativo", "Devolvido", "Atrasado"
    
    // Construtor vazio
    public Emprestimo() {
        this.dataEmprestimo = new Date();
        this.status = "Ativo";
    }
    
    // Construtor completo
    public Emprestimo(Livro livro, Usuario usuario, Date dataPrevistaDevolucao) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = new Date();
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.status = "Ativo";
    }
    
    // Getters e Setters
    public Livro getLivro() {
        return livro;
    }
    
    public void setLivro(Livro livro) {
        this.livro = livro;
    }
    
    public Usuario getUsuario() {
        return usuario;
    }
    
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }
    
    public void setDataEmprestimo(Date dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }
    
    public Date getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }
    
    public void setDataPrevistaDevolucao(Date dataPrevistaDevolucao) {
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    // Método para finalizar empréstimo
    public void devolver() {
        this.status = "Devolvido";
        if (this.livro != null) {
            this.livro.devolver();
        }
    }
    
    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String livroInfo = (livro != null) ? livro.getTitulo() : "N/A";
        String usuarioInfo = (usuario != null) ? usuario.getNome() : "N/A";
        
        return "Empréstimo: Livro: " + livroInfo + 
               " | Usuário: " + usuarioInfo + 
               " | Data: " + sdf.format(dataEmprestimo) + 
               " | Status: " + status;
    }
}

