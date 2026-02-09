package controller;

import modelo.Usuario;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller para gerenciar usuários SEM banco de dados
 * Simula persistência usando ArrayList
 * @author Ricardo Willian
 */
public class UsuarioController {
    private static List<Usuario> usuarios = new ArrayList<>();
    private static int proximoId = 1;
    
    // Inicializa com alguns dados de exemplo
    static {
        Usuario usuario1 = new Usuario();
        usuario1.setId(proximoId++);
        usuario1.setNome("Maria Silva");
        usuario1.setCpf("123.456.789-00");
        usuario1.setEmail("maria@email.com");
        usuario1.setTelefone("(11) 98765-4321");
        usuario1.setEndereco("Rua das Flores, 123");
        usuario1.setTipo("Aluno");
        usuario1.setAtivo(true);
        usuarios.add(usuario1);
        
        Usuario usuario2 = new Usuario();
        usuario2.setId(proximoId++);
        usuario2.setNome("João Santos");
        usuario2.setCpf("987.654.321-00");
        usuario2.setEmail("joao@email.com");
        usuario2.setTelefone("(11) 91234-5678");
        usuario2.setEndereco("Av. Principal, 456");
        usuario2.setTipo("Professor");
        usuario2.setAtivo(true);
        usuarios.add(usuario2);
    }
    
    public boolean inserir(Usuario usuario) {
        usuario.setId(proximoId++);
        usuario.setAtivo(true);
        return usuarios.add(usuario);
    }
    
    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios);
    }
    
    public Usuario buscarPorId(int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        return null;
    }
    
    public Usuario buscarPorCpf(String cpf) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCpf().equals(cpf)) {
                return usuario;
            }
        }
        return null;
    }
    
    public List<Usuario> buscarPorNome(String nome) {
        List<Usuario> resultado = new ArrayList<>();
        for (Usuario usuario : usuarios) {
            if (usuario.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(usuario);
            }
        }
        return resultado;
    }
    
    public boolean atualizar(Usuario usuario) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getId() == usuario.getId()) {
                usuarios.set(i, usuario);
                return true;
            }
        }
        return false;
    }
    
    public boolean deletar(int id) {
        return usuarios.removeIf(usuario -> usuario.getId() == id);
    }
}
