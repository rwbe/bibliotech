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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;

import dao.EmprestimoDAO;
import dao.LivroDAO;
import dao.UsuarioDAO;
import modelo.Emprestimo;
import modelo.Livro;
import modelo.Usuario;

/**
 * Tela de Devolucoes de livros emprestados
 * @author Ricardo Willian
 */
public class TelaDevolucoes extends JFrame {

    private JTable tabela;
    private DefaultTableModel tableModel;

    private JTextField txtFiltro;

    private JButton btnAtualizar;
    private JButton btnRegistrarDevolucao;
    private JButton btnFechar;

    private EmprestimoDAO emprestimoDAO;
    private UsuarioDAO usuarioDAO;
    private LivroDAO livroDAO;

    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public TelaDevolucoes() {
        emprestimoDAO = new EmprestimoDAO();
        usuarioDAO = new UsuarioDAO();
        livroDAO = new LivroDAO();

        inicializarComponentes();
        carregarDados();

        // Atualizacao automatica da multa/status enquanto a tela estiver aberta
        // (a cada 60s, recalcula os valores exibidos)
        Timer timer = new Timer(60000, e -> carregarDados());
        timer.start();
    }

    private void inicializarComponentes() {
        setTitle("Devolucoes");
        // Mesmo tamanho da TelaConsultaLivros
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Topo
        JPanel painelTopo = new JPanel(new GridBagLayout());
        painelTopo.setBackground(new Color(230, 126, 34));
        painelTopo.setPreferredSize(new Dimension(900, 70));

        JLabel lblTituloPagina = new JLabel("Devolucoes");
        lblTituloPagina.setFont(new Font("Arial", Font.BOLD, 26));
        lblTituloPagina.setForeground(Color.WHITE);
        painelTopo.add(lblTituloPagina);
        add(painelTopo, BorderLayout.NORTH);

        // Centro (filtro + tabela)
        JPanel painelCentro = new JPanel(new BorderLayout());
        painelCentro.setBackground(Color.WHITE);
        painelCentro.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel painelFiltro = new JPanel(new GridBagLayout());
        painelFiltro.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        painelFiltro.add(new JLabel("Pesquisar (ID Emprestimo / ID Usuario / ID Livro):"), gbc);

        txtFiltro = new JTextField();
        txtFiltro.setPreferredSize(new Dimension(220, 28));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        painelFiltro.add(txtFiltro, gbc);
        gbc.weightx = 0;

        btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBackground(new Color(52, 152, 219));
        btnAtualizar.setForeground(Color.DARK_GRAY);
        btnAtualizar.setFont(new Font("Arial", Font.BOLD, 13));
        btnAtualizar.setFocusPainted(false);
        btnAtualizar.addActionListener(this::onAtualizar);
        gbc.gridx = 2;
        painelFiltro.add(btnAtualizar, gbc);

        painelCentro.add(painelFiltro, BorderLayout.NORTH);

        // Tabela (menos IDs para nao poluir)
        String[] colunas = {
                "Emprestimo",
                "Livro",
                "Usuario",
                "Emprestimo",
                "Prev. Devolucao",
                "Status",
                "Multa (R$)"
        };

        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(tableModel);
        tabela.setRowHeight(24);
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        // Esconde a primeira coluna (ID do emprestimo) para manter interno,
        // mas sem "poluir" a tela. Ela sera usada ao registrar devolucao.
        tabela.getColumnModel().getColumn(0).setMinWidth(0);
        tabela.getColumnModel().getColumn(0).setMaxWidth(0);
        tabela.getColumnModel().getColumn(0).setPreferredWidth(0);

        JScrollPane scroll = new JScrollPane(tabela);
        painelCentro.add(scroll, BorderLayout.CENTER);

        add(painelCentro, BorderLayout.CENTER);

        // Rodape (botoes)
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        painelBotoes.setBackground(Color.WHITE);

        btnRegistrarDevolucao = new JButton("Registrar Devolucao");
        btnRegistrarDevolucao.setBackground(new Color(46, 204, 113));
        btnRegistrarDevolucao.setForeground(Color.DARK_GRAY);
        btnRegistrarDevolucao.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegistrarDevolucao.setFocusPainted(false);
        btnRegistrarDevolucao.addActionListener(this::onRegistrarDevolucao);
        painelBotoes.add(btnRegistrarDevolucao);

        btnFechar = new JButton("Fechar");
        btnFechar.setBackground(new Color(231, 76, 60));
        btnFechar.setForeground(Color.DARK_GRAY);
        btnFechar.setFont(new Font("Arial", Font.BOLD, 14));
        btnFechar.setFocusPainted(false);
        btnFechar.addActionListener(e -> dispose());
        painelBotoes.add(btnFechar);

        add(painelBotoes, BorderLayout.SOUTH);
    }

    private void onAtualizar(ActionEvent e) {
        carregarDados();
    }

    private void carregarDados() {
        try {
            emprestimoDAO.atualizarStatusAtrasados();

            List<Emprestimo> emprestimos;

            String filtro = txtFiltro.getText().trim();
            if (!filtro.isEmpty()) {
                int id = Integer.parseInt(filtro);

                // Tentativa 1: emprestimo por ID
                Emprestimo emp = emprestimoDAO.buscarPorId(id);
                if (emp != null) {
                    emprestimos = java.util.Arrays.asList(emp);
                } else {
                    // Tentativa 2: listar por usuario
                    List<Emprestimo> porUsuario = emprestimoDAO.listarPorUsuario(id);
                    if (porUsuario != null && !porUsuario.isEmpty()) {
                        emprestimos = porUsuario;
                    } else {
                        // Tentativa 3: listar por livro
                        emprestimos = emprestimoDAO.listarPorLivro(id);
                    }
                }
            } else {
                emprestimos = emprestimoDAO.listarAtivos();
            }

            tableModel.setRowCount(0);

            Date agora = new Date();

            for (Emprestimo emp : emprestimos) {
                if (emp == null) continue;
                if (emp.getStatus() != null && emp.getStatus().equalsIgnoreCase("DEVOLVIDO")) {
                    continue;
                }

                Livro livro = livroDAO.buscarPorId(emp.getIdLivro());
                Usuario usuario = usuarioDAO.buscarPorId(emp.getIdUsuario());

                String tituloLivro = (livro != null) ? livro.getTitulo() : "(Nao encontrado)";
                String nomeUsuario = (usuario != null) ? usuario.getNome() : "(Nao encontrado)";

                String dataEmp = formatarData(emp.getDataEmprestimo());
                String dataPrev = formatarData(emp.getDataPrevistaDevolucao());

                double multaEstimada = calcularMultaEstimada(emp.getDataPrevistaDevolucao(), agora);

                tableModel.addRow(new Object[] {
                        emp.getId(),               // coluna escondida
                        tituloLivro,
                        nomeUsuario,
                        dataEmp,
                        dataPrev,
                        emp.getStatus(),
                        String.format("%.2f", multaEstimada)
                });
            }

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "O filtro deve ser um numero (ID).", "Aviso", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void onRegistrarDevolucao(ActionEvent e) {
        try {
            int row = tabela.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Selecione um emprestimo na tabela.");
                return;
            }

            int idEmprestimo = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
            Emprestimo emp = emprestimoDAO.buscarPorId(idEmprestimo);
            if (emp == null) {
                JOptionPane.showMessageDialog(this, "Emprestimo não encontrado.");
                return;
            }

            Usuario usuario = usuarioDAO.buscarPorId(emp.getIdUsuario());

            // Verificar se o usuário já possui 3 livros emprestados (RN01)
            if (usuario != null && !podeEmprestar(usuario)) {
                JOptionPane.showMessageDialog(this, "O usuário já possui 3 livros emprestados. Não é possível realizar novos empréstimos.");
                return;
            }

            // Confirmar devolução
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Confirmar devolucao do emprestimo #" + idEmprestimo + "?",
                    "Confirmacao",
                    JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) return;

            boolean ok = emprestimoDAO.registrarDevolucao(idEmprestimo);
            if (!ok) {
                JOptionPane.showMessageDialog(this, "Erro ao registrar devolucao!");
                return;
            }

            Livro livro = livroDAO.buscarPorId(emp.getIdLivro());
            if (livro != null) {
                int novaQuantidade = livro.getQuantidadeDisponivel() + 1;
                livroDAO.atualizarQuantidadeDisponivel(emp.getIdLivro(), novaQuantidade);
            }

            JOptionPane.showMessageDialog(this, "Devolucao registrada com sucesso!");
            carregarDados();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private String formatarData(Date d) {
        if (d == null) return "";
        return sdf.format(d);
    }

    // Verificar se o usuário pode emprestar mais livros (RN01)
    private boolean podeEmprestar(Usuario usuario) {
        int livrosEmprestados = emprestimoDAO.contarLivrosEmprestados(usuario.getId());
        return livrosEmprestados < 3;
    }

    // Calcular multa (RN05)
    private double calcularMultaEstimada(Date dataPrevista, Date hoje) {
        if (dataPrevista == null || hoje == null) return 0.0;
        if (!hoje.after(dataPrevista)) return 0.0;

        long diff = hoje.getTime() - dataPrevista.getTime();
        long dias = diff / (1000L * 60 * 60 * 24);
        if (dias < 0) dias = 0;
        return dias * 2.0;
    }
}
