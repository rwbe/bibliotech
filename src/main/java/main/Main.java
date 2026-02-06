/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;

import modelo.*;
import java.util.Date;
import java.util.Calendar;

/**
 *
 * @author Rwbe
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║    SISTEMA DE GESTAO DE BIBLIOTECA - SENAC               ║");
        System.out.println("║    Etapa 1: Modelagem e Requisitos                       ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
        
        // ========== TESTE 1: CADASTRO DE LIVROS ==========
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│ TESTE 1: Cadastro de Livros                            │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        
        Livro livro1 = new Livro();
        livro1.setTitulo("Clean Code");
        livro1.setAutor("Robert C. Martin");
        livro1.setIsbn("978-0132350884");
        livro1.setAnoPublicacao(2008);
        livro1.setDisponivel(true);
        
        Livro livro2 = new Livro("Dom Casmurro", "Vidas Secas", 
                                  "978-0201633610", 1900);
        
        System.out.println("✓ Livro 1 cadastrado:");
        System.out.println("  Titulo: " + livro1.getTitulo());
        System.out.println("  Autor: " + livro1.getAutor());
        System.out.println("  ISBN: " + livro1.getIsbn());
        System.out.println("  Ano: " + livro1.getAnoPublicacao());
        System.out.println("  Disponivel: " + (livro1.isDisponivel() ? "Sim" : "Nao"));
        System.out.println();
        
        System.out.println("✓ Livro 2 cadastrado:");
        System.out.println("  " + livro2.toString());
        System.out.println();
        
        // ========== TESTE 2: CADASTRO DE USUÁRIOS ==========
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│ TESTE 2: Cadastro de Usuarios                          │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        
        Usuario usuario1 = new Usuario();
        usuario1.setNome("Rodrigo Silva");
        usuario1.setCpf("123.456.789-00");
        usuario1.setTelefone("(11) 98765-4321");
        usuario1.setEmail("rodrigo.silva@email.com");
        usuario1.setEndereco("Rua das Flores, 123 - Sao Paulo/SP");
        
        Usuario usuario2 = new Usuario("Maria Santos", "987.654.321-00", 
                                       "maria.santos@email.com", 
                                       "(11) 91234-5678", 
                                       "Av. Paulista, 1000 - Sao Paulo/SP");
        
        System.out.println("✓ Usuario 1 cadastrado:");
        System.out.println("  Nome: " + usuario1.getNome());
        System.out.println("  CPF: " + usuario1.getCpf());
        System.out.println("  Telefone: " + usuario1.getTelefone());
        System.out.println("  Email: " + usuario1.getEmail());
        System.out.println("  Endereco: " + usuario1.getEndereco());
        System.out.println();
        
        System.out.println("✓ Usuario 2 cadastrado:");
        System.out.println("  " + usuario2.toString());
        System.out.println();
        
        // ========== TESTE 3: REGISTRO DE EMPRÉSTIMOS ==========
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│ TESTE 3: Registro de Emprestimos                       │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        
        // Criar data de devolução prevista (14 dias a partir de hoje)
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 14);
        Date dataDevolucao = cal.getTime();
        
        Emprestimo emprestimo1 = new Emprestimo();
        emprestimo1.setLivro(livro1);
        emprestimo1.setUsuario(usuario1);
        emprestimo1.setDataEmprestimo(new Date());
        emprestimo1.setDataPrevistaDevolucao(dataDevolucao);
        emprestimo1.setStatus("Ativo");
        
        // Marcar livro como emprestado
        livro1.emprestar();
        
        System.out.println("✓ Emprestimo registrado:");
        System.out.println("  " + emprestimo1.toString());
        System.out.println();
        
        // ========== TESTE 4: FUNCIONALIDADE DE DEVOLUÇÃO ==========
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│ TESTE 4: Devolucao de Livro                            │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        
        System.out.println("Status antes da devolucao:");
        System.out.println("  Livro disponivel? " + (livro1.isDisponivel() ? "Sim" : "Nao"));
        System.out.println("  Status emprestimo: " + emprestimo1.getStatus());
        System.out.println();
        
        // Devolver livro
        emprestimo1.devolver();
        
        System.out.println("Status apos a devolucao:");
        System.out.println("  Livro disponivel? " + (livro1.isDisponivel() ? "Sim" : "Nao"));
        System.out.println("  Status emprestimo: " + emprestimo1.getStatus());
        System.out.println();
        
        // ========== RESUMO FINAL ==========
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║ ✓ TODOS OS TESTES EXECUTADOS COM SUCESSO!               ║");
        System.out.println("║                                                           ║");
        System.out.println("║ Classes testadas:                                         ║");
        System.out.println("║   • Livro (atributos e metodos)                           ║");
        System.out.println("║   • Usuario (atributos e metodos)                         ║");
        System.out.println("║   • Emprestimo (atributos e metodos)                      ║");
        System.out.println("║                                                           ║");
        System.out.println("║ Proxima etapa: Desenvolver interfaces UI/UX              ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
    }
}

