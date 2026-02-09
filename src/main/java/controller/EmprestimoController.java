package controller;

import modelo.Emprestimo;
import modelo.Livro;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Controller para gerenciar empréstimos SEM banco de dados
 * Simula persistência usando ArrayList
 * @author Ricardo Willian
 */
public class EmprestimoController {
    private static List<Emprestimo> emprestimos = new ArrayList<>();
    private static int proximoId = 1;
    private static LivroController livroController = new LivroController();
    
    public boolean inserir(Emprestimo emprestimo) {
        // Verifica disponibilidade do livro
        Livro livro = livroController.buscarPorId(emprestimo.getIdLivro());
        if (livro != null && livro.getQuantidadeDisponivel() > 0) {
            emprestimo.setId(proximoId++);
            emprestimo.setDataEmprestimo(new Date());
            emprestimo.setStatus("Ativo");
            
            // Reduz quantidade disponível
            livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);
            livroController.atualizar(livro);
            
            return emprestimos.add(emprestimo);
        }
        return false;
    }
    
    public List<Emprestimo> listarTodos() {
        return new ArrayList<>(emprestimos);
    }
    
    public Emprestimo buscarPorId(int id) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getId() == id) {
                return emprestimo;
            }
        }
        return null;
    }
    
    public List<Emprestimo> listarPorUsuario(int idUsuario) {
        List<Emprestimo> resultado = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getIdUsuario() == idUsuario) {
                resultado.add(emprestimo);
            }
        }
        return resultado;
    }
    
    public List<Emprestimo> listarAtivos() {
        List<Emprestimo> resultado = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            if ("Ativo".equals(emprestimo.getStatus())) {
                resultado.add(emprestimo);
            }
        }
        return resultado;
    }
    
    public boolean realizarDevolucao(int idEmprestimo) {
        Emprestimo emprestimo = buscarPorId(idEmprestimo);
        if (emprestimo != null && "Ativo".equals(emprestimo.getStatus())) {
            emprestimo.setDataDevolucao(new Date());
            emprestimo.setStatus("Devolvido");
            
            // Aumenta quantidade disponível
            Livro livro = livroController.buscarPorId(emprestimo.getIdLivro());
            if (livro != null) {
                livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() + 1);
                livroController.atualizar(livro);
            }
            
            return true;
        }
        return false;
    }
    
    public boolean atualizar(Emprestimo emprestimo) {
        for (int i = 0; i < emprestimos.size(); i++) {
            if (emprestimos.get(i).getId() == emprestimo.getId()) {
                emprestimos.set(i, emprestimo);
                return true;
            }
        }
        return false;
    }
}
