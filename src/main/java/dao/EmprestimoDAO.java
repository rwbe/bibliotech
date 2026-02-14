package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import conexao.ConexaoBD;
import modelo.Emprestimo;

/**
 * Classe DAO para operações com Emprestimo no banco de dados
 * @author Ricardo Willian
 */
public class EmprestimoDAO {

    // Valor da multa por dia de atraso
    private static final double VALOR_MULTA_POR_DIA = 2.0;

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
            stmt.setDouble(5, calcularMulta(emprestimo)); // Calcula multa no momento da inserção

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
            stmt.setDouble(6, calcularMulta(emprestimo)); // Calcula multa automaticamente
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
        String sql = "UPDATE emprestimos SET data_devolucao = NOW(), status = 'DEVOLVIDO', " +
                     "multa = DATEDIFF(NOW(), data_prevista_devolucao) * ? WHERE id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, VALOR_MULTA_POR_DIA);
            stmt.setInt(2, idEmprestimo);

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
        String sql = "SELECT e.*, l.titulo AS nome_livro, u.nome AS nome_usuario " +
                     "FROM emprestimos e " +
                     "INNER JOIN livros l ON e.id_livro = l.id " +
                     "INNER JOIN usuarios u ON e.id_usuario = u.id " +
                     "WHERE e.id = ?";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Emprestimo emp = extrairEmprestimoDoResultSet(rs);
                emp.setMulta(calcularMulta(emp));
                return emp;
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
        String sql = "SELECT e.*, l.titulo AS nome_livro, u.nome AS nome_usuario " +
                     "FROM emprestimos e " +
                     "INNER JOIN livros l ON e.id_livro = l.id " +
                     "INNER JOIN usuarios u ON e.id_usuario = u.id " +
                     "ORDER BY e.data_emprestimo DESC";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Emprestimo emp = extrairEmprestimoDoResultSet(rs);
                emp.setMulta(calcularMulta(emp));
                emprestimos.add(emp);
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
        atualizarMultas();
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT " +
             "e.id AS id, " +                 // Coluna 0 → ID
             "l.titulo AS nome_livro, " +     // Coluna 1 → Livro
             "u.nome AS nome_usuario, " +     // Coluna 2 → Usuário
             "e.data_emprestimo, " +          // Coluna 3 → Empréstimo
             "e.data_prevista_devolucao, " +  // Coluna 4 → Prev. Devolução
             "e.status, " +                   // Coluna 5 → Status
             "e.multa " +                     // Coluna 6 → Multa
             "FROM emprestimos e " +
             "INNER JOIN livros l ON e.id_livro = l.id " +
             "INNER JOIN usuarios u ON e.id_usuario = u.id " +
             "ORDER BY e.data_emprestimo DESC";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
             Emprestimo emp = extrairEmprestimoDoResultSet(rs);
             emp.setMulta(calcularMulta(emp)); // garante cálculo em memória
             emprestimos.add(emp);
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
        String sql = "SELECT e.*, l.titulo AS nome_livro, u.nome AS nome_usuario " +
                     "FROM emprestimos e " +
                     "INNER JOIN livros l ON e.id_livro = l.id " +
                     "INNER JOIN usuarios u ON e.id_usuario = u.id " +
                     "WHERE e.status = 'EMPRESTADO' AND e.data_prevista_devolucao < CURDATE() " +
                     "ORDER BY e.data_prevista_devolucao";

        try (Connection conn = ConexaoBD.getConexao();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Emprestimo emp = extrairEmprestimoDoResultSet(rs);
                emp.setMulta(calcularMulta(emp));
                emprestimos.add(emp);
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
        String sql = "SELECT e.*, l.titulo AS nome_livro, u.nome AS nome_usuario " +
                     "FROM emprestimos e " +
                     "INNER JOIN livros l ON e.id_livro = l.id " +
                     "INNER JOIN usuarios u ON e.id_usuario = u.id " +
                     "WHERE e.id_usuario = ? ORDER BY e.data_emprestimo DESC";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Emprestimo emp = extrairEmprestimoDoResultSet(rs);
                emp.setMulta(calcularMulta(emp));
                emprestimos.add(emp);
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
        String sql = "SELECT e.*, l.titulo AS nome_livro, u.nome AS nome_usuario " +
                     "FROM emprestimos e " +
                     "INNER JOIN livros l ON e.id_livro = l.id " +
                     "INNER JOIN usuarios u ON e.id_usuario = u.id " +
                     "WHERE e.id_livro = ? ORDER BY e.data_emprestimo DESC";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idLivro);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Emprestimo emp = extrairEmprestimoDoResultSet(rs);
                emp.setMulta(calcularMulta(emp));
                emprestimos.add(emp);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos do livro: " + e.getMessage());
        }

        return emprestimos;
    }

    // Método para listar empréstimos por nome de usuário ou título de livro
     public List<Emprestimo> listarPorUsuarioOuLivro(String filtro) {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT e.*, l.titulo AS nome_livro, u.nome AS nome_usuario " +
                     "FROM emprestimos e " +
                     "INNER JOIN livros l ON e.id_livro = l.id " +
                     "INNER JOIN usuarios u ON e.id_usuario = u.id " +
                     "WHERE u.nome LIKE ? OR l.titulo LIKE ? " +
                     "ORDER BY e.data_emprestimo DESC";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String filtroComAcento = "%" + filtro + "%";
            stmt.setString(1, filtroComAcento);
            stmt.setString(2, filtroComAcento);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Emprestimo emp = extrairEmprestimoDoResultSet(rs);
                emp.setMulta(calcularMulta(emp));
                emprestimos.add(emp);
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
     * Atualizar todas as multas de empréstimos atrasados
     */
    public void atualizarMultas() {
        String sql = "UPDATE emprestimos SET multa = DATEDIFF(CURDATE(), data_prevista_devolucao) * ? " +
                 "WHERE status IN ('EMPRESTADO','ATRASADO') AND data_prevista_devolucao < CURDATE()";

        try (Connection conn = ConexaoBD.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, VALOR_MULTA_POR_DIA);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar multas: " + e.getMessage());
        }
    }

    /**
     * Método auxiliar para extrair um Emprestimo do ResultSet
     */
    private Emprestimo extrairEmprestimoDoResultSet(ResultSet rs) throws SQLException {
        Emprestimo emp = new Emprestimo();

        emp.setId(rs.getInt("id"));
        emp.setNomeLivro(rs.getString("nome_livro"));
        emp.setNomeUsuario(rs.getString("nome_usuario"));
        emp.setDataEmprestimo(rs.getTimestamp("data_emprestimo"));
        emp.setDataPrevistaDevolucao(rs.getDate("data_prevista_devolucao"));
        emp.setStatus(rs.getString("status"));
        emp.setMulta(rs.getDouble("multa"));

        // 🔥 CAMPOS NOVOS (ESSENCIAL)
        try {
            emp.setNomeLivro(rs.getString("nome_livro"));
            emp.setNomeUsuario(rs.getString("nome_usuario"));
        } catch (SQLException ignored) {
            // Caso a query não tenha JOIN (evita crash)
        }

        return emp;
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
            if (rs.next()) quantidade = rs.getInt(1);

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
            if (rs.next() && rs.getInt(1) > 0) return true;

        } catch (SQLException e) {
            System.err.println("Erro ao verificar se o livro está emprestado: " + e.getMessage());
        }

        return false;
    }
     /**
     * Calcular multa de um empréstimo
     */
    private double calcularMulta(Emprestimo emprestimo) {
        if ("EMPRESTADO".equals(emprestimo.getStatus()) || "ATRASADO".equals(emprestimo.getStatus())) {
            Date hoje = new Date(System.currentTimeMillis());
            long atraso = hoje.getTime() - emprestimo.getDataPrevistaDevolucao().getTime();
            long dias = atraso / (1000 * 60 * 60 * 24);
            return dias > 0 ? dias * VALOR_MULTA_POR_DIA : 0;
        }
        return emprestimo.getMulta();
    }
}
