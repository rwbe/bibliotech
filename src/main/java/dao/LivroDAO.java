package dao;

import conexao.ConexaoBD;
import modelo.Livro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe DAO para operações com Livro no banco de dados
 * @author Ricardo Willian
 */
public class LivroDAO {

    /**
     * Inserir um novo livro no banco de dados
     */
    public boolean inserir(Livro livro) {
        String sql = "INSERT INTO livros (titulo, isbn, ano_publicacao, quantidade_total, " +
                     "quantidade_disponivel, id_categoria, id_autor, data_cadastro) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, NOW())";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getIsbn());
            stmt.setInt(3, livro.getAnoPublicacao());
            stmt.setInt(4, livro.getQuantidadeTotal());
            stmt.setInt(5, livro.getQuantidadeDisponivel());
            stmt.setInt(6, livro.getIdCategoria());
            stmt.setInt(7, livro.getIdAutor());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao inserir livro: " + e.getMessage());
            return false;
        }
    }

    /**
     * Atualizar um livro existente
     */
    public boolean atualizar(Livro livro) {
        String sql = "UPDATE livros SET titulo = ?, isbn = ?, ano_publicacao = ?, " +
                     "quantidade_total = ?, quantidade_disponivel = ?, " +
                     "id_categoria = ?, id_autor = ? WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getIsbn());
            stmt.setInt(3, livro.getAnoPublicacao());
            stmt.setInt(4, livro.getQuantidadeTotal());
            stmt.setInt(5, livro.getQuantidadeDisponivel());
            stmt.setInt(6, livro.getIdCategoria());
            stmt.setInt(7, livro.getIdAutor());
            stmt.setInt(8, livro.getId());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar livro: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletar um livro por ID
     */
    public boolean deletar(int id) {
        String sql = "DELETE FROM livros WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao deletar livro: " + e.getMessage());
            return false;
        }
    }

    /**
     * Buscar livro por ID
     */
    public Livro buscarPorId(int id) {
        String sql = "SELECT * FROM livros WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extrairLivroDoResultSet(rs);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar livro: " + e.getMessage());
        }

        return null;
    }

    /**
     * Listar todos os livros
     */
    public List<Livro> listarTodos() {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros ORDER BY titulo";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                livros.add(extrairLivroDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar livros: " + e.getMessage());
        }

        return livros;
    }

    /**
     * Buscar livros por título (pesquisa parcial)
     */
    public List<Livro> buscarPorTitulo(String titulo) {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros WHERE titulo LIKE ? ORDER BY titulo";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + titulo + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                livros.add(extrairLivroDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar livros por título: " + e.getMessage());
        }

        return livros;
    }

    /**
     * Buscar livros disponíveis para empréstimo
     */
    public List<Livro> listarDisponiveis() {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros WHERE quantidade_disponivel > 0 ORDER BY titulo";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                livros.add(extrairLivroDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar livros disponíveis: " + e.getMessage());
        }

        return livros;
    }

    /**
     * Atualizar quantidade disponível após empréstimo
     */
    public boolean atualizarQuantidadeDisponivel(int idLivro, int novaQuantidade) {
        String sql = "UPDATE livros SET quantidade_disponivel = ? WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, novaQuantidade);
            stmt.setInt(2, idLivro);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar quantidade: " + e.getMessage());
            return false;
        }
    }

    /**
     * Método auxiliar para extrair um Livro do ResultSet
     */
    private Livro extrairLivroDoResultSet(ResultSet rs) throws SQLException {
        Livro livro = new Livro();
        livro.setId(rs.getInt("id"));
        livro.setTitulo(rs.getString("titulo"));
        livro.setIsbn(rs.getString("isbn"));
        livro.setAnoPublicacao(rs.getInt("ano_publicacao"));
        livro.setQuantidadeTotal(rs.getInt("quantidade_total"));
        livro.setQuantidadeDisponivel(rs.getInt("quantidade_disponivel"));
        livro.setIdCategoria(rs.getInt("id_categoria"));
        livro.setIdAutor(rs.getInt("id_autor"));
        livro.setDataCadastro(rs.getTimestamp("data_cadastro"));
        return livro;
    }
}
