package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável pela conexão com o banco de dados MySQL
 * @author Ricardo Willian
 */
public class ConexaoBD {

    // Configurações do banco de dados
    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca_db";
    private static final String USUARIO = "root";
    private static final String SENHA = "";

    private static Connection conexao = null;

    /**
     * Método para obter a conexão com o banco de dados
     * @return Connection
     */
    public static Connection getConexao() {
        try {
            if (conexao == null || conexao.isClosed()) {
                // Carrega o driver JDBC do MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Estabelece a conexão
                conexao = DriverManager.getConnection(URL, USUARIO, SENHA);

                System.out.println("Conexao estabelecida com sucesso!");
            }
            return conexao;

        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC não encontrado!");
            e.printStackTrace();
            return null;

        } catch (SQLException e) {
            System.err.println("Erro ao conectar com o banco de dados!");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Método para fechar a conexão com o banco de dados
     */
    public static void fecharConexao() {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
                System.out.println("Conexao fechada com sucesso!");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexao!");
            e.printStackTrace();
        }
    }

    /**
     * Método para testar a conexão
     */
    public static boolean testarConexao() {
        Connection conn = getConexao();
        if (conn != null) {
            System.out.println("✓ Teste de conexao bem-sucedido!");
            return true;
        } else {
            System.out.println("✗ Falha no teste de conexao!");
            return false;
        }
    }
}
