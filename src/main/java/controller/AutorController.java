package controller;

import modelo.Autor;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller para gerenciar autores SEM banco de dados
 * Simula persistência usando ArrayList
 * @author Ricardo Willian
 */
public class AutorController {
    private static List<Autor> autores = new ArrayList<>();
    private static int proximoId = 1;
    
    // Inicializa com alguns autores de exemplo
    static {
        Autor autor1 = new Autor();
        autor1.setId(proximoId++);
        autor1.setNome("Machado de Assis");
        autor1.setNacionalidade("Brasileiro");
        autor1.setBiografia("Escritor brasileiro, considerado um dos maiores da literatura");
        autores.add(autor1);
        
        Autor autor2 = new Autor();
        autor2.setId(proximoId++);
        autor2.setNome("George Orwell");
        autor2.setNacionalidade("Britânico");
        autor2.setBiografia("Escritor britânico, autor de 1984 e A Revolução dos Bichos");
        autores.add(autor2);
        
        Autor autor3 = new Autor();
        autor3.setId(proximoId++);
        autor3.setNome("J.R.R. Tolkien");
        autor3.setNacionalidade("Britânico");
        autor3.setBiografia("Autor de O Senhor dos Anéis e O Hobbit");
        autores.add(autor3);
        
        Autor autor4 = new Autor();
        autor4.setId(proximoId++);
        autor4.setNome("Clarice Lispector");
        autor4.setNacionalidade("Brasileira");
        autor4.setBiografia("Escritora brasileira de renome internacional");
        autores.add(autor4);
    }
    
    public boolean inserir(Autor autor) {
        autor.setId(proximoId++);
        return autores.add(autor);
    }
    
    public List<Autor> listarTodos() {
        return new ArrayList<>(autores);
    }
    
    public Autor buscarPorId(int id) {
        for (Autor autor : autores) {
            if (autor.getId() == id) {
                return autor;
            }
        }
        return null;
    }
    
    public List<Autor> buscarPorNome(String nome) {
        List<Autor> resultado = new ArrayList<>();
        for (Autor autor : autores) {
            if (autor.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(autor);
            }
        }
        return resultado;
    }
    
    public boolean atualizar(Autor autor) {
        for (int i = 0; i < autores.size(); i++) {
            if (autores.get(i).getId() == autor.getId()) {
                autores.set(i, autor);
                return true;
            }
        }
        return false;
    }
    
    public boolean deletar(int id) {
        return autores.removeIf(autor -> autor.getId() == id);
    }
}
