package views;

import controller.LivroController;
import controller.UsuarioController;
import controller.EmprestimoController;
import modelo.Livro;
import modelo.Usuario;
import modelo.Emprestimo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Tela de Realização de Empréstimos - ETAPA 3 (SEM BANCO DE DADOS)
 * @author Ricardo Willian
 */
public class TelaEmprestimo extends JFrame {
    
    private JComboBox<Livro> cmbLivro;
    private JComboBox<Usuario> cmbUsuario;
    private JSpinner spinnerDias;
    private JButton btnRealizarEmprestimo;
    private JButton btnFechar;
    
    private LivroController livroController;
    private UsuarioController usuarioController;
    private EmprestimoController emprestimoController;
    
    public TelaEmprestimo() {
        livroController = new LivroController();
        usuarioController = new UsuarioController();
        emprestimoController = new EmprestimoController();
        
        inicializarComponentes();
        carregarLivrosDisponiveis();
        carregarUsuariosAtivos();
    }
    
    private void inicializarComponentes() {
        setTitle("Realizar Empréstimo");
        setSize(550, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Painel do topo
        JPanel painelTopo = new JPanel(new GridBagLayout());
        painelTopo.setBackground(new Color(155, 89, 182));
        painelTopo.setPreferredSize(new Dimension(550, 60));
        
        JLabel lblTituloPagina = new JLabel("Realizar Empréstimo");
        lblTituloPagina.setFont(new Font("Arial", Font.BOLD, 22));
        lblTituloPagina.setForeground(Color.WHITE);
        painelTopo.add(lblTituloPagina);
        
        add(painelTopo, BorderLayout.NORTH);
        
        // Painel central com formulário
        JPanel painelCentral = new JPanel(new GridBagLayout());
        painelCentral.setBackground(Color.WHITE);
        painelCentral.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Livro
        gbc.gridx = 0;
        gbc.gridy = 0;
        painelCentral.add(new JLabel("Selecione o Livro:"), gbc);
        
        cmbLivro = new JComboBox<>();
        cmbLivro.setPreferredSize(new Dimension(300, 30));
        gbc.gridx = 1;
        painelCentral.add(cmbLivro, gbc);
        
        // Usuário
        gbc.gridx = 0;
        gbc.gridy = 1;
        painelCentral.add(new JLabel("Selecione o Usuário:"), gbc);
        
        cmbUsuario = new JComboBox<>();
        cmbUsuario.setPreferredSize(new Dimension(300, 30));
        gbc.gridx = 1;
        painelCentral.add(cmbUsuario, gbc);
        
        // Dias para devolução
        gbc.gridx = 0;
        gbc.gridy = 2;
        painelCentral.add(new JLabel("Prazo (dias):"), gbc);
        
        SpinnerNumberModel spinnerModel = new SpinnerNumberModel(7, 1, 30, 1);
        spinnerDias = new JSpinner(spinnerModel);
        spinnerDias.setPreferredSize(new Dimension(100, 30));
        gbc.gridx = 1;
        painelCentral.add(spinnerDias, gbc);
        
        add(painelCentral, BorderLayout.CENTER);
        
        // Painel inferior com botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 30));
        painelBotoes.setBackground(Color.WHITE);
        
        btnRealizarEmprestimo = new JButton("Realizar Empréstimo");
        btnRealizarEmprestimo.setBackground(new Color(46, 204, 113));
        btnRealizarEmprestimo.setForeground(Color.DARK_GRAY);
        btnRealizarEmprestimo.setFont(new Font("Arial", Font.BOLD, 14));
        btnRealizarEmprestimo.setFocusPainted(false);
        btnRealizarEmprestimo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarEmprestimo();
            }
        });
        painelBotoes.add(btnRealizarEmprestimo);
        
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
    
    private void carregarLivrosDisponiveis() {
        List<Livro> livros = livroController.listarTodos();
        // Filtra apenas livros com quantidade disponível
        for (Livro livro : livros) {
            if (livro.getQuantidadeDisponivel() > 0) {
                cmbLivro.addItem(livro);
            }
        }
    }
    
    private void carregarUsuariosAtivos() {
        List<Usuario> usuarios = usuarioController.listarTodos();
        // Filtra apenas usuários ativos
        for (Usuario usuario : usuarios) {
            if (usuario.isAtivo()) {
                cmbUsuario.addItem(usuario);
            }
        }
    }
    
    private void realizarEmprestimo() {
        if (cmbLivro.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecione um livro!");
            return;
        }
        
        if (cmbUsuario.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário!");
            return;
        }
        
        Livro livroSelecionado = (Livro) cmbLivro.getSelectedItem();
        Usuario usuarioSelecionado = (Usuario) cmbUsuario.getSelectedItem();
        int diasEmprestimo = (Integer) spinnerDias.getValue();
        
        // Verifica disponibilidade
        if (livroSelecionado.getQuantidadeDisponivel() <= 0) {
            JOptionPane.showMessageDialog(this, 
                "Livro sem exemplares disponíveis no momento!");
            return;
        }
        
        // Calcula data prevista de devolução
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, diasEmprestimo);
        Date dataPrevistaDevolucao = calendar.getTime();
        
        // Cria empréstimo
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setIdLivro(livroSelecionado.getId());
        emprestimo.setIdUsuario(usuarioSelecionado.getId());
        emprestimo.setDataPrevistaDevolucao(dataPrevistaDevolucao);
        
        // Realiza empréstimo usando Controller
        if (emprestimoController.inserir(emprestimo)) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            JOptionPane.showMessageDialog(this,
                "✅ Empréstimo realizado com sucesso!\n\n" +
                "Livro: " + livroSelecionado.getTitulo() + "\n" +
                "Usuário: " + usuarioSelecionado.getNome() + "\n" +
                "Data de Empréstimo: " + sdf.format(new Date()) + "\n" +
                "Data Prevista de Devolução: " + sdf.format(dataPrevistaDevolucao) + "\n" +
                "Prazo: " + diasEmprestimo + " dias\n\n" +
                "Nota: Dados salvos temporariamente (sem banco de dados)");
            
            // Recarrega livros disponíveis
            cmbLivro.removeAllItems();
            carregarLivrosDisponiveis();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Erro ao realizar empréstimo!\n" +
                "Verifique se há exemplares disponíveis.");
        }
    }
}
