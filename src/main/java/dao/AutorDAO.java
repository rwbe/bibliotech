package dao;

import conexao.ConexaoBD;
import modelo.Autor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe DAO para operações com Autor no banco de dados
 * @author Ricardo Willian
 */
public class AutorDAO {

    /**
     * Inserir um novo autor
     */
    public boolean inserir(Autor autor) {
        String sql = "INSERT INTO autores (nome, nacionalidade, biografia) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, autor.getNome());
            stmt.setString(2, autor.getNacionalidade());
            stmt.setString(3, autor.getBiografia());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao inserir autor: " + e.getMessage());
            return false;
        }
    }

    /**
     * Atualizar um autor existente
     */
    public boolean atualizar(Autor autor) {
        String sql = "UPDATE autores SET nome = ?, nacionalidade = ?, biografia = ? WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, autor.getNome());
            stmt.setString(2, autor.getNacionalidade());
            stmt.setString(3, autor.getBiografia());
            stmt.setInt(4, autor.getId());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar autor: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletar um autor por ID
     */
    public boolean deletar(int id) {
        String sql = "DELETE FROM autores WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao deletar autor: " + e.getMessage());
            return false;
        }
    }

    /**
     * Buscar autor por ID
     */
    public Autor buscarPorId(int id) {
        String sql = "SELECT * FROM autores WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extrairAutorDoResultSet(rs);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar autor: " + e.getMessage());
        }

        return null;
    }

    /**
     * Listar todos os autores
     */
    public List<Autor> listarTodos() {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM autores ORDER BY nome";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                autores.add(extrairAutorDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar autores: " + e.getMessage());
        }

        return autores;
    }

    /**
     * Buscar autores por nome (pesquisa parcial)
     */
    public List<Autor> buscarPorNome(String nome) {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM autores WHERE nome LIKE ? ORDER BY nome";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                autores.add(extrairAutorDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar autores por nome: " + e.getMessage());
        }

        return autores;
    }

    /**
     * Método auxiliar para extrair um Autor do ResultSet
     */
    private Autor extrairAutorDoResultSet(ResultSet rs) throws SQLException {
        Autor autor = new Autor();
        autor.setId(rs.getInt("id"));
        autor.setNome(rs.getString("nome"));
        autor.setNacionalidade(rs.getString("nacionalidade"));
        autor.setBiografia(rs.getString("biografia"));
        return autor;
    }
}
