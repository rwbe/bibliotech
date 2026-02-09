package dao;

import conexao.ConexaoBD;
import modelo.Emprestimo;
import modelo.Livro;
import modelo.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe DAO para operações com Emprestimo no banco de dados
 * @author Ricardo Willian
 */
public class EmprestimoDAO {

    /**
     * Inserir um novo empréstimo no banco de dados
     */
    public boolean inserir(Emprestimo emprestimo) {
        String sql = "INSERT INTO emprestimos (id_livro, id_usuario, data_emprestimo, " +
                     "data_prevista_devolucao, status, multa) VALUES (?, ?, NOW(), ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, emprestimo.getIdLivro());
            stmt.setInt(2, emprestimo.getIdUsuario());
            stmt.setDate(3, new java.sql.Date(emprestimo.getDataPrevistaDevolucao().getTime()));
            stmt.setString(4, emprestimo.getStatus());
            stmt.setDouble(5, emprestimo.getMulta());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao inserir empréstimo: " + e.getMessage());
            return false;
        }
    }

    /**
     * Atualizar um empréstimo existente
     */
    public boolean atualizar(Emprestimo emprestimo) {
        String sql = "UPDATE emprestimos SET id_livro = ?, id_usuario = ?, " +
                     "data_prevista_devolucao = ?, data_devolucao = ?, " +
                     "status = ?, multa = ? WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, emprestimo.getIdLivro());
            stmt.setInt(2, emprestimo.getIdUsuario());
            stmt.setDate(3, new java.sql.Date(emprestimo.getDataPrevistaDevolucao().getTime()));

            if (emprestimo.getDataDevolucao() != null) {
                stmt.setDate(4, new java.sql.Date(emprestimo.getDataDevolucao().getTime()));
            } else {
                stmt.setNull(4, Types.DATE);
            }

            stmt.setString(5, emprestimo.getStatus());
            stmt.setDouble(6, emprestimo.getMulta());
            stmt.setInt(7, emprestimo.getId());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar empréstimo: " + e.getMessage());
            return false;
        }
    }

    /**
     * Registrar devolução de um empréstimo
     */
    public boolean registrarDevolucao(int idEmprestimo) {
        String sql = "UPDATE emprestimos SET data_devolucao = NOW(), status = 'DEVOLVIDO' " +
                     "WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idEmprestimo);
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao registrar devolução: " + e.getMessage());
            return false;
        }
    }

    /**
     * Buscar empréstimo por ID
     */
    public Emprestimo buscarPorId(int id) {
        String sql = "SELECT * FROM emprestimos WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return extrairEmprestimoDoResultSet(rs);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar empréstimo: " + e.getMessage());
        }

        return null;
    }

    /**
     * Listar todos os empréstimos
     */
    public List<Emprestimo> listarTodos() {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos ORDER BY data_emprestimo DESC";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                emprestimos.add(extrairEmprestimoDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos: " + e.getMessage());
        }

        return emprestimos;
    }

    /**
     * Listar empréstimos ativos (não devolvidos)
     */
    public List<Emprestimo> listarAtivos() {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos WHERE status = 'EMPRESTADO' OR status = 'ATRASADO' " +
                     "ORDER BY data_prevista_devolucao";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                emprestimos.add(extrairEmprestimoDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos ativos: " + e.getMessage());
        }

        return emprestimos;
    }

    /**
     * Listar empréstimos atrasados
     */
    public List<Emprestimo> listarAtrasados() {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos WHERE status = 'EMPRESTADO' " +
                     "AND data_prevista_devolucao < CURDATE() " +
                     "ORDER BY data_prevista_devolucao";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                emprestimos.add(extrairEmprestimoDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos atrasados: " + e.getMessage());
        }

        return emprestimos;
    }

    /**
     * Listar empréstimos de um usuário específico
     */
    public List<Emprestimo> listarPorUsuario(int idUsuario) {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos WHERE id_usuario = ? " +
                     "ORDER BY data_emprestimo DESC";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                emprestimos.add(extrairEmprestimoDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos do usuário: " + e.getMessage());
        }

        return emprestimos;
    }

    /**
     * Listar empréstimos de um livro específico
     */
    public List<Emprestimo> listarPorLivro(int idLivro) {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos WHERE id_livro = ? " +
                     "ORDER BY data_emprestimo DESC";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idLivro);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                emprestimos.add(extrairEmprestimoDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos do livro: " + e.getMessage());
        }

        return emprestimos;
    }

    // Método para listar empréstimos por nome de usuário ou título de livro
    public List<Emprestimo> listarPorUsuarioOuLivro(String filtro) {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos e " +
                     "INNER JOIN livros l ON e.id_livro = l.id " +
                     "INNER JOIN usuarios u ON e.id_usuario = u.id " +
                     "WHERE u.nome LIKE ? OR l.titulo LIKE ? " +
                     "ORDER BY e.data_emprestimo DESC";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String filtroComAcento = "%" + filtro + "%";
            stmt.setString(1, filtroComAcento);  // Filtro para nome do usuário
            stmt.setString(2, filtroComAcento);  // Filtro para título do livro

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                emprestimos.add(extrairEmprestimoDoResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos por usuário ou livro: " + e.getMessage());
        }

        return emprestimos;
    }

    /**
     * Atualizar status de empréstimos atrasados
     */
    public void atualizarStatusAtrasados() {
        String sql = "UPDATE emprestimos SET status = 'ATRASADO' " +
                     "WHERE status = 'EMPRESTADO' AND data_prevista_devolucao < CURDATE()";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar status de atrasados: " + e.getMessage());
        }
    }

    /**
     * Método auxiliar para extrair um Emprestimo do ResultSet
     */
    private Emprestimo extrairEmprestimoDoResultSet(ResultSet rs) throws SQLException {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(rs.getInt("id"));
        emprestimo.setIdLivro(rs.getInt("id_livro"));
        emprestimo.setIdUsuario(rs.getInt("id_usuario"));
        emprestimo.setDataEmprestimo(rs.getTimestamp("data_emprestimo"));
        emprestimo.setDataPrevistaDevolucao(rs.getDate("data_prevista_devolucao"));

        Date dataDevolucao = rs.getDate("data_devolucao");
        if (dataDevolucao != null) {
            emprestimo.setDataDevolucao(dataDevolucao);
        }

        emprestimo.setStatus(rs.getString("status"));
        emprestimo.setMulta(rs.getDouble("multa"));
        return emprestimo;
    }

    /**
     * Contar quantos livros um usuário tem emprestados (status "EMPRESTADO")
     */
    public int contarLivrosEmprestados(int usuarioId) {
        int quantidade = 0;
        String sql = "SELECT COUNT(*) FROM emprestimos WHERE id_usuario = ? AND status = 'EMPRESTADO'";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                quantidade = rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao contar livros emprestados: " + e.getMessage());
        }

        return quantidade;
    }

    /**
     * Verificar se o livro já está emprestado
     */
    public boolean isLivroEmprestado(int idLivro) {
        String sql = "SELECT COUNT(*) FROM emprestimos WHERE id_livro = ? AND status = 'EMPRESTADO'";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idLivro);
            ResultSet rs = stmt.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {
                return true;  // O livro já está emprestado
            }

        } catch (SQLException e) {
            System.err.println("Erro ao verificar se o livro está emprestado: " + e.getMessage());
        }

        return false;  // O livro não está emprestado
    }
}
