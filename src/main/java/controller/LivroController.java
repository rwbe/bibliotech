package controller;

import modelo.Livro;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller para gerenciar livros SEM banco de dados
 * Simula persistência usando ArrayList
 * @author Ricardo Willian
 */
public class LivroController {
    private static List<Livro> livros = new ArrayList<>();
    private static int proximoId = 1;
    
    // Inicializa com alguns dados de exemplo
    static {
        Livro livro1 = new Livro();
        livro1.setId(proximoId++);
        livro1.setTitulo("Dom Casmurro");
        livro1.setIsbn("978-8535908871");
        livro1.setAnoPublicacao(1899);
        livro1.setQuantidadeTotal(5);
        livro1.setQuantidadeDisponivel(5);
        livro1.setIdCategoria(1);
        livro1.setIdAutor(1);
        livros.add(livro1);
        
        Livro livro2 = new Livro();
        livro2.setId(proximoId++);
        livro2.setTitulo("1984");
        livro2.setIsbn("978-8535914849");
        livro2.setAnoPublicacao(1949);
        livro2.setQuantidadeTotal(3);
        livro2.setQuantidadeDisponivel(3);
        livro2.setIdCategoria(2);
        livro2.setIdAutor(2);
        livros.add(livro2);
        
        Livro livro3 = new Livro();
        livro3.setId(proximoId++);
        livro3.setTitulo("O Senhor dos Anéis");
        livro3.setIsbn("978-8533613379");
        livro3.setAnoPublicacao(1954);
        livro3.setQuantidadeTotal(4);
        livro3.setQuantidadeDisponivel(2);
        livro3.setIdCategoria(3);
        livro3.setIdAutor(3);
        livros.add(livro3);
    }
    
    public boolean inserir(Livro livro) {
        livro.setId(proximoId++);
        return livros.add(livro);
    }
    
    public List<Livro> listarTodos() {
        return new ArrayList<>(livros);
    }
    
    public Livro buscarPorId(int id) {
        for (Livro livro : livros) {
            if (livro.getId() == id) {
                return livro;
            }
        }
        return null;
    }
    
    public List<Livro> buscarPorTitulo(String titulo) {
        List<Livro> resultado = new ArrayList<>();
        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultado.add(livro);
            }
        }
        return resultado;
    }
    
    public boolean atualizar(Livro livro) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getId() == livro.getId()) {
                livros.set(i, livro);
                return true;
            }
        }
        return false;
    }
    
    public boolean deletar(int id) {
        return livros.removeIf(livro -> livro.getId() == id);
    }
}
