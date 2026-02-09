package controller;

import modelo.Categoria;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller para gerenciar categorias SEM banco de dados
 * Simula persistência usando ArrayList
 * @author Ricardo Willian
 */
public class CategoriaController {
    private static List<Categoria> categorias = new ArrayList<>();
    private static int proximoId = 1;
    
    // Inicializa com algumas categorias de exemplo
    static {
        Categoria cat1 = new Categoria();
        cat1.setId(proximoId++);
        cat1.setNome("Literatura Brasileira");
        cat1.setDescricao("Obras de autores brasileiros");
        categorias.add(cat1);
        
        Categoria cat2 = new Categoria();
        cat2.setId(proximoId++);
        cat2.setNome("Ficção Científica");
        cat2.setDescricao("Obras de ficção científica e futuristas");
        categorias.add(cat2);
        
        Categoria cat3 = new Categoria();
        cat3.setId(proximoId++);
        cat3.setNome("Fantasia");
        cat3.setDescricao("Obras de fantasia e aventura");
        categorias.add(cat3);
        
        Categoria cat4 = new Categoria();
        cat4.setId(proximoId++);
        cat4.setNome("Técnico");
        cat4.setDescricao("Livros técnicos e acadêmicos");
        categorias.add(cat4);
        
        Categoria cat5 = new Categoria();
        cat5.setId(proximoId++);
        cat5.setNome("Romance");
        cat5.setDescricao("Obras românticas");
        categorias.add(cat5);
    }
    
    public boolean inserir(Categoria categoria) {
        categoria.setId(proximoId++);
        return categorias.add(categoria);
    }
    
    public List<Categoria> listarTodas() {
        return new ArrayList<>(categorias);
    }
    
    public Categoria buscarPorId(int id) {
        for (Categoria categoria : categorias) {
            if (categoria.getId() == id) {
                return categoria;
            }
        }
        return null;
    }
    
    public boolean atualizar(Categoria categoria) {
        for (int i = 0; i < categorias.size(); i++) {
            if (categorias.get(i).getId() == categoria.getId()) {
                categorias.set(i, categoria);
                return true;
            }
        }
        return false;
    }
    
    public boolean deletar(int id) {
        return categorias.removeIf(cat -> cat.getId() == id);
    }
}
