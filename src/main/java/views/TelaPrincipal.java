package views;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Tela Principal do Sistema - Menu - ETAPA 3 (SEM BANCO DE DADOS)
 * @author Ricardo Willian
 */
public class TelaPrincipal extends JFrame {
    
    public TelaPrincipal() {
        inicializarComponentes();
    }
    
    private void inicializarComponentes() {
        // Configurações da janela
        setTitle("Sistema de Gestão de Biblioteca - Menu Principal");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Painel do topo com título
        JPanel painelTopo = new JPanel(new GridBagLayout());
        painelTopo.setBackground(new Color(52, 73, 94));
        painelTopo.setPreferredSize(new Dimension(800, 80));
        
        JLabel lblTitulo = new JLabel("Sistema de Gestão de Biblioteca");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        painelTopo.add(lblTitulo);
        
        add(painelTopo, BorderLayout.NORTH);
        
        // Painel central com botões do menu
        JPanel painelCentral = new JPanel(new GridBagLayout());
        painelCentral.setBackground(new Color(236, 240, 241));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Botão Cadastrar Livro
        JButton btnCadastrarLivro = criarBotaoMenu("Cadastrar Livro", new Color(52, 152, 219));
        gbc.gridx = 0;
        gbc.gridy = 0;
        painelCentral.add(btnCadastrarLivro, gbc);
        
        btnCadastrarLivro.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaCadastroLivro().setVisible(true);
            }
        });
        
        // Botão Cadastrar Usuário
        JButton btnCadastrarUsuario = criarBotaoMenu("Cadastrar Usuário", new Color(46, 204, 113));
        gbc.gridx = 1;
        gbc.gridy = 0;
        painelCentral.add(btnCadastrarUsuario, gbc);
        
        btnCadastrarUsuario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaCadastroUsuario().setVisible(true);
            }
        });
        
        // Botão Realizar Empréstimo
        JButton btnRealizarEmprestimo = criarBotaoMenu("Realizar Empréstimo", new Color(155, 89, 182));
        gbc.gridx = 0;
        gbc.gridy = 1;
        painelCentral.add(btnRealizarEmprestimo, gbc);
        
        btnRealizarEmprestimo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaEmprestimo().setVisible(true);
            }
        });
        
        // Botão Consultar Livros
        JButton btnConsultarLivros = criarBotaoMenu("Consultar Livros", new Color(32, 43, 44));
        gbc.gridx = 1;
        gbc.gridy = 1;
        painelCentral.add(btnConsultarLivros, gbc);
        
        btnConsultarLivros.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new TelaConsultaLivros().setVisible(true);
            }
        });
        
        // Botão Devoluções (Funcionalidade futura)
        JButton btnDevolucoes = criarBotaoMenu("Devoluções", new Color(230, 126, 34));
        gbc.gridx = 0;
        gbc.gridy = 2;
        painelCentral.add(btnDevolucoes, gbc);
        
        btnDevolucoes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, 
                    "🚧 Funcionalidade em desenvolvimento!\n\n" +
                    "Esta funcionalidade será implementada na próxima etapa.");
            }
        });
        
        // Botão Relatórios (Funcionalidade futura)
        JButton btnRelatorios = criarBotaoMenu("Relatórios", new Color(21, 118, 125));
        gbc.gridx = 1;
        gbc.gridy = 2;
        painelCentral.add(btnRelatorios, gbc);
        
        btnRelatorios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, 
                    "🚧 Funcionalidade em desenvolvimento!\n\n" +
                    "Esta funcionalidade será implementada na próxima etapa.");
            }
        });
        
        add(painelCentral, BorderLayout.CENTER);
        
        // Painel inferior com informações
        JPanel painelRodape = new JPanel();
        painelRodape.setBackground(new Color(52, 73, 94));
        painelRodape.setPreferredSize(new Dimension(800, 60));
        painelRodape.setLayout(new BoxLayout(painelRodape, BoxLayout.Y_AXIS));
        painelRodape.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblRodape1 = new JLabel("Sistema desenvolvido como Projeto Integrador - SENAC");
        lblRodape1.setForeground(Color.WHITE);
        lblRodape1.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelRodape.add(lblRodape1);
        
        JLabel lblRodape2 = new JLabel("Etapa 3: Interfaces Swing (sem conexão com banco de dados)");
        lblRodape2.setForeground(new Color(149, 165, 166));
        lblRodape2.setFont(new Font("Arial", Font.ITALIC, 11));
        lblRodape2.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelRodape.add(lblRodape2);
        
        add(painelRodape, BorderLayout.SOUTH);
    }
    
    /**
     * Método auxiliar para criar botões do menu com estilo
     */
    private JButton criarBotaoMenu(String texto, Color cor) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.BOLD, 16));
        botao.setPreferredSize(new Dimension(300, 80));
        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Efeito hover
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(cor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(cor);
            }
        });
        
        return botao;
    }
    
    public static void main(String[] args) {
        // Define o look and feel do sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Inicia a aplicação
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TelaPrincipal().setVisible(true);
            }
        });
    }
}
