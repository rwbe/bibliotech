package views;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import dao.EmprestimoDAO;
import dao.LivroDAO;
import dao.UsuarioDAO;
import modelo.Emprestimo;
import modelo.Livro;
import modelo.Usuario;

/**
 * Tela de Realização de Empréstimos
 * @author Ricardo Willian
 */
public class TelaEmprestimo extends JFrame {

    private JComboBox<Livro> cmbLivro;
    private JComboBox<Usuario> cmbUsuario;
    private JSpinner spinnerDias;
    private JButton btnRealizarEmprestimo;
    private JButton btnFechar;

    private LivroDAO livroDAO;
    private UsuarioDAO usuarioDAO;
    private EmprestimoDAO emprestimoDAO;

    public TelaEmprestimo() {
        livroDAO = new LivroDAO();
        usuarioDAO = new UsuarioDAO();
        emprestimoDAO = new EmprestimoDAO();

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
        List<Livro> livros = livroDAO.listarDisponiveis();
        for (Livro livro : livros) {
            cmbLivro.addItem(livro);
        }
    }

    private void carregarUsuariosAtivos() {
        List<Usuario> usuarios = usuarioDAO.listarAtivos();
        for (Usuario usuario : usuarios) {
            cmbUsuario.addItem(usuario);
        }
    }

   private void realizarEmprestimo() {
        try {
            // Validações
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
            int diasPrazo = (Integer) spinnerDias.getValue();

             // Verificar se o livro já está emprestado
            if (emprestimoDAO.isLivroEmprestado(livroSelecionado.getId())) {
                JOptionPane.showMessageDialog(this, "Este livro já está emprestado!");
                return;
            }

             // Verificar disponibilidade do livro
            if (livroSelecionado.getQuantidadeDisponivel() <= 0) {
                JOptionPane.showMessageDialog(this, "Este livro não está disponível no momento!");
                return;
            }

             // Verificar se o livro tem algum empréstimo atrasado
             List<Emprestimo> emprestimosDoLivro = emprestimoDAO.listarPorLivro(livroSelecionado.getId());
             for (Emprestimo emprestimo : emprestimosDoLivro) {
             if ("ATRASADO".equals(emprestimo.getStatus())) {
             JOptionPane.showMessageDialog(this, "Este livro está atrasado e não pode ser emprestado novamente até que seja devolvido.");
             return;
            }
        }

            // Calcular data prevista de devolução
            Calendar calendario = Calendar.getInstance();
            calendario.add(Calendar.DAY_OF_MONTH, diasPrazo);
            Date dataPrevistaDevolucao = calendario.getTime();

            // Criar empréstimo
            Emprestimo emprestimo = new Emprestimo();
            emprestimo.setIdLivro(livroSelecionado.getId());
            emprestimo.setIdUsuario(usuarioSelecionado.getId());
            emprestimo.setDataPrevistaDevolucao(dataPrevistaDevolucao);
            emprestimo.setStatus("EMPRESTADO");
            emprestimo.setMulta(0.0);

            // Salvar empréstimo
            if (emprestimoDAO.inserir(emprestimo)) {
                // Atualizar quantidade disponível do livro
                int novaQuantidade = livroSelecionado.getQuantidadeDisponivel() - 1;
                livroDAO.atualizarQuantidadeDisponivel(livroSelecionado.getId(), novaQuantidade);

                JOptionPane.showMessageDialog(this,
                    "Empréstimo realizado com sucesso!\n" +
                    "Data de devolução: " + new java.text.SimpleDateFormat("dd/MM/yyyy").format(dataPrevistaDevolucao));

                // Recarregar livros disponíveis
                cmbLivro.removeAllItems();
                carregarLivrosDisponiveis();

            } else {
                JOptionPane.showMessageDialog(this, "Erro ao realizar empréstimo!");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
