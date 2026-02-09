package views;

import controller.LivroController;
import controller.CategoriaController;
import controller.AutorController;
import modelo.Livro;
import modelo.Categoria;
import modelo.Autor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Tela de Cadastro de Livros - ETAPA 3 (SEM BANCO DE DADOS)
 * @author Ricardo Willian
 */
public class TelaCadastroLivro extends JFrame {
    
    private JTextField txtTitulo;
    private JTextField txtIsbn;
    private JTextField txtAnoPublicacao;
    private JTextField txtQuantidade;
    private JComboBox<Categoria> cmbCategoria;
    private JComboBox<Autor> cmbAutor;
    private JButton btnSalvar;
    private JButton btnLimpar;
    private JButton btnFechar;
    
    private LivroController livroController;
    private CategoriaController categoriaController;
    private AutorController autorController;
    
    public TelaCadastroLivro() {
        livroController = new LivroController();
        categoriaController = new CategoriaController();
        autorController = new AutorController();
        
        inicializarComponentes();
        carregarCategorias();
        carregarAutores();
    }
    
    private void inicializarComponentes() {
        setTitle("Cadastro de Livros");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Painel do topo
        JPanel painelTopo = new JPanel(new GridBagLayout());
        painelTopo.setBackground(new Color(52, 152, 219));
        painelTopo.setPreferredSize(new Dimension(500, 60));
        
        JLabel lblTituloPagina = new JLabel("Cadastro de Livros");
        lblTituloPagina.setFont(new Font("Arial", Font.BOLD, 22));
        lblTituloPagina.setForeground(Color.WHITE);
        painelTopo.add(lblTituloPagina);
        
        add(painelTopo, BorderLayout.NORTH);
        
        // Painel central com formulário
        JPanel painelCentral = new JPanel(new GridBagLayout());
        painelCentral.setBackground(Color.WHITE);
        painelCentral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título
        gbc.gridx = 0;
        gbc.gridy = 0;
        painelCentral.add(new JLabel("Título:"), gbc);
        
        txtTitulo = new JTextField(20);
        gbc.gridx = 1;
        painelCentral.add(txtTitulo, gbc);
        
        // ISBN
        gbc.gridx = 0;
        gbc.gridy = 1;
        painelCentral.add(new JLabel("ISBN:"), gbc);
        
        txtIsbn = new JTextField(20);
        gbc.gridx = 1;
        painelCentral.add(txtIsbn, gbc);
        
        // Ano de Publicação
        gbc.gridx = 0;
        gbc.gridy = 2;
        painelCentral.add(new JLabel("Ano de Publicação:"), gbc);
        
        txtAnoPublicacao = new JTextField(20);
        gbc.gridx = 1;
        painelCentral.add(txtAnoPublicacao, gbc);
        
        // Quantidade
        gbc.gridx = 0;
        gbc.gridy = 3;
        painelCentral.add(new JLabel("Quantidade:"), gbc);
        
        txtQuantidade = new JTextField(20);
        gbc.gridx = 1;
        painelCentral.add(txtQuantidade, gbc);
        
        // Categoria
        gbc.gridx = 0;
        gbc.gridy = 4;
        painelCentral.add(new JLabel("Categoria:"), gbc);
        
        cmbCategoria = new JComboBox<>();
        gbc.gridx = 1;
        painelCentral.add(cmbCategoria, gbc);
        
        // Autor
        gbc.gridx = 0;
        gbc.gridy = 5;
        painelCentral.add(new JLabel("Autor:"), gbc);
        
        cmbAutor = new JComboBox<>();
        gbc.gridx = 1;
        painelCentral.add(cmbAutor, gbc);
        
        add(painelCentral, BorderLayout.CENTER);
        
        // Painel inferior com botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 30));
        painelBotoes.setBackground(Color.WHITE);
        
        btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(new Color(46, 204, 113));
        btnSalvar.setForeground(Color.DARK_GRAY);
        btnSalvar.setFont(new Font("Arial", Font.BOLD, 14));
        btnSalvar.setFocusPainted(false);
        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarLivro();
            }
        });
        painelBotoes.add(btnSalvar);
        
        btnLimpar = new JButton("Limpar");
        btnLimpar.setBackground(new Color(52, 152, 219));
        btnLimpar.setForeground(Color.DARK_GRAY);
        btnLimpar.setFont(new Font("Arial", Font.BOLD, 14));
        btnLimpar.setFocusPainted(false);
        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparCampos();
            }
        });
        painelBotoes.add(btnLimpar);
        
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
    }
    
    private void carregarCategorias() {
        List<Categoria> categorias = categoriaController.listarTodas();
        for (Categoria cat : categorias) {
            cmbCategoria.addItem(cat);
        }
    }
    
    private void carregarAutores() {
        List<Autor> autores = autorController.listarTodos();
        for (Autor autor : autores) {
            cmbAutor.addItem(autor);
        }
    }
    
    private void salvarLivro() {
        try {
            // Validação dos campos
            if (txtTitulo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha o título do livro!");
                txtTitulo.requestFocus();
                return;
            }
            
            if (txtIsbn.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha o ISBN!");
                txtIsbn.requestFocus();
                return;
            }
            
            if (cmbCategoria.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Selecione uma categoria!");
                return;
            }
            
            if (cmbAutor.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Selecione um autor!");
                return;
            }
            
            // Criar objeto Livro
            Livro livro = new Livro();
            livro.setTitulo(txtTitulo.getText());
            livro.setIsbn(txtIsbn.getText());
            livro.setAnoPublicacao(Integer.parseInt(txtAnoPublicacao.getText()));
            livro.setQuantidadeTotal(Integer.parseInt(txtQuantidade.getText()));
            livro.setQuantidadeDisponivel(Integer.parseInt(txtQuantidade.getText()));
            
            Categoria categoriaSelecionada = (Categoria) cmbCategoria.getSelectedItem();
            Autor autorSelecionado = (Autor) cmbAutor.getSelectedItem();
            
            livro.setIdCategoria(categoriaSelecionada.getId());
            livro.setIdAutor(autorSelecionado.getId());
            
            // Salvar usando Controller (simulação sem banco de dados)
            if (livroController.inserir(livro)) {
                JOptionPane.showMessageDialog(this, 
                    "✅ Livro cadastrado com sucesso!\n\n" +
                    "Título: " + livro.getTitulo() + "\n" +
                    "ISBN: " + livro.getIsbn() + "\n" +
                    "Quantidade: " + livro.getQuantidadeTotal() + "\n\n" +
                    "Nota: Dados salvos temporariamente (sem banco de dados)");
                limparCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao cadastrar livro!");
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Preencha corretamente os campos numéricos!\n" +
                "Ano e Quantidade devem ser números inteiros.");
        }
    }
    
    private void limparCampos() {
        txtTitulo.setText("");
        txtIsbn.setText("");
        txtAnoPublicacao.setText("");
        txtQuantidade.setText("");
        if (cmbCategoria.getItemCount() > 0) {
            cmbCategoria.setSelectedIndex(0);
        }
        if (cmbAutor.getItemCount() > 0) {
            cmbAutor.setSelectedIndex(0);
        }
        txtTitulo.requestFocus();
    }
}
