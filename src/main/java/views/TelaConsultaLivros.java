package views;

import controller.LivroController;
import modelo.Livro;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Tela de Consulta de Livros - ETAPA 3 (SEM BANCO DE DADOS)
 * @author Ricardo Willian
 */
public class TelaConsultaLivros extends JFrame {
    
    private JTextField txtBusca;
    private JButton btnBuscar;
    private JButton btnMostrarTodos;
    private JButton btnFechar;
    private JTable tabelaLivros;
    private DefaultTableModel modeloTabela;
    
    private LivroController livroController;
    
    public TelaConsultaLivros() {
        livroController = new LivroController();
        inicializarComponentes();
        carregarTodosLivros();
    }
    
    private void inicializarComponentes() {
        setTitle("Consulta de Livros");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Painel do topo
        JPanel painelTopo = new JPanel(new GridBagLayout());
        painelTopo.setBackground(new Color(52, 73, 94));
        painelTopo.setPreferredSize(new Dimension(900, 60));
        
        JLabel lblTituloPagina = new JLabel("🔍 Consulta de Livros");
        lblTituloPagina.setFont(new Font("Arial", Font.BOLD, 22));
        lblTituloPagina.setForeground(Color.WHITE);
        painelTopo.add(lblTituloPagina);
        
        add(painelTopo, BorderLayout.NORTH);
        
        // Painel de busca
        JPanel painelBusca = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        painelBusca.setBackground(Color.WHITE);
        
        painelBusca.add(new JLabel("Buscar por título:"));
        
        txtBusca = new JTextField(30);
        painelBusca.add(txtBusca);
        
        btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(52, 152, 219));
        btnBuscar.setForeground(Color.DARK_GRAY);
        btnBuscar.setFont(new Font("Arial", Font.BOLD, 12));
        btnBuscar.setFocusPainted(false);
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarLivros();
            }
        });
        painelBusca.add(btnBuscar);
        
        btnMostrarTodos = new JButton("Mostrar Todos");
        btnMostrarTodos.setBackground(new Color(46, 204, 113));
        btnMostrarTodos.setForeground(Color.DARK_GRAY);
        btnMostrarTodos.setFont(new Font("Arial", Font.BOLD, 12));
        btnMostrarTodos.setFocusPainted(false);
        btnMostrarTodos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                carregarTodosLivros();
            }
        });
        painelBusca.add(btnMostrarTodos);
        
        add(painelBusca, BorderLayout.NORTH);
        
        // Painel central com tabela
        JPanel painelCentral = new JPanel(new BorderLayout());
        painelCentral.setBackground(Color.WHITE);
        painelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Configuração da tabela
        String[] colunas = {"ID", "Título", "ISBN", "Ano", "Qtd Total", "Qtd Disponível", "Status"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabela não editável
            }
        };
        
        tabelaLivros = new JTable(modeloTabela);
        tabelaLivros.setRowHeight(25);
        tabelaLivros.getTableHeader().setReorderingAllowed(false);
        tabelaLivros.getTableHeader().setBackground(new Color(52, 73, 94));
        tabelaLivros.getTableHeader().setForeground(Color.DARK_GRAY);
        tabelaLivros.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabelaLivros.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Ajusta largura das colunas
        tabelaLivros.getColumnModel().getColumn(0).setPreferredWidth(40);
        tabelaLivros.getColumnModel().getColumn(1).setPreferredWidth(250);
        tabelaLivros.getColumnModel().getColumn(2).setPreferredWidth(120);
        tabelaLivros.getColumnModel().getColumn(3).setPreferredWidth(60);
        tabelaLivros.getColumnModel().getColumn(4).setPreferredWidth(80);
        tabelaLivros.getColumnModel().getColumn(5).setPreferredWidth(100);
        tabelaLivros.getColumnModel().getColumn(6).setPreferredWidth(100);
        
        JScrollPane scrollPane = new JScrollPane(tabelaLivros);
        painelCentral.add(scrollPane, BorderLayout.CENTER);
        
        add(painelCentral, BorderLayout.CENTER);
        
        // Painel inferior com botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 30));
        painelBotoes.setBackground(Color.WHITE);
        
        btnFechar = new JButton("Fechar");
        btnFechar.setBackground(new Color(231, 76, 60));
        btnFechar.setForeground(Color.DARK_GRAY);
        btnFechar.setFont(new Font("Arial", Font.BOLD, 14));
        btnFechar.setFocusPainted(false);
        btnFechar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        painelBotoes.add(btnFechar);
        
        add(painelBotoes, BorderLayout.SOUTH);
        
        // Permite buscar ao pressionar Enter no campo de busca
        txtBusca.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarLivros();
            }
        });
    }
    
    private void carregarTodosLivros() {
        modeloTabela.setRowCount(0); // Limpa tabela
        
        List<Livro> livros = livroController.listarTodos();
        
        if (livros.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Nenhum livro cadastrado no sistema.\n\n" +
                "Nota: Os dados são temporários (sem banco de dados)");
            return;
        }
        
        for (Livro livro : livros) {
            String status = livro.getQuantidadeDisponivel() > 0 ? "Disponível" : "Indisponível";
            
            Object[] linha = {
                livro.getId(),
                livro.getTitulo(),
                livro.getIsbn(),
                livro.getAnoPublicacao(),
                livro.getQuantidadeTotal(),
                livro.getQuantidadeDisponivel(),
                status
            };
            modeloTabela.addRow(linha);
        }
        
        txtBusca.setText("");
    }
    
    private void buscarLivros() {
        String termoBusca = txtBusca.getText().trim();
        
        if (termoBusca.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite um termo para buscar!");
            txtBusca.requestFocus();
            return;
        }
        
        modeloTabela.setRowCount(0); // Limpa tabela
        
        List<Livro> livros = livroController.buscarPorTitulo(termoBusca);
        
        if (livros.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Nenhum livro encontrado com o termo: \"" + termoBusca + "\"");
            return;
        }
        
        for (Livro livro : livros) {
            String status = livro.getQuantidadeDisponivel() > 0 ? "Disponível" : "Indisponível";
            
            Object[] linha = {
                livro.getId(),
                livro.getTitulo(),
                livro.getIsbn(),
                livro.getAnoPublicacao(),
                livro.getQuantidadeTotal(),
                livro.getQuantidadeDisponivel(),
                status
            };
            modeloTabela.addRow(linha);
        }
    }
}
