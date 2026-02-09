package views;

import controller.UsuarioController;
import modelo.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Tela de Cadastro de Usuários - ETAPA 3 (SEM BANCO DE DADOS)
 * @author Ricardo Willian
 */
public class TelaCadastroUsuario extends JFrame {
    
    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtEmail;
    private JTextField txtTelefone;
    private JTextField txtEndereco;
    private JComboBox<String> cmbTipo;
    private JButton btnSalvar;
    private JButton btnLimpar;
    private JButton btnFechar;
    
    private UsuarioController usuarioController;
    
    public TelaCadastroUsuario() {
        usuarioController = new UsuarioController();
        inicializarComponentes();
    }
    
    private void inicializarComponentes() {
        setTitle("Cadastro de Usuários");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Painel do topo
        JPanel painelTopo = new JPanel(new GridBagLayout());
        painelTopo.setBackground(new Color(46, 204, 113));
        painelTopo.setPreferredSize(new Dimension(500, 60));
        
        JLabel lblTituloPagina = new JLabel("Cadastro de Usuários");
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
        
        // Nome
        gbc.gridx = 0;
        gbc.gridy = 0;
        painelCentral.add(new JLabel("Nome:"), gbc);
        
        txtNome = new JTextField(20);
        gbc.gridx = 1;
        painelCentral.add(txtNome, gbc);
        
        // CPF
        gbc.gridx = 0;
        gbc.gridy = 1;
        painelCentral.add(new JLabel("CPF:"), gbc);
        
        txtCpf = new JTextField(20);
        gbc.gridx = 1;
        painelCentral.add(txtCpf, gbc);
        
        // Email
        gbc.gridx = 0;
        gbc.gridy = 2;
        painelCentral.add(new JLabel("Email:"), gbc);
        
        txtEmail = new JTextField(20);
        gbc.gridx = 1;
        painelCentral.add(txtEmail, gbc);
        
        // Telefone
        gbc.gridx = 0;
        gbc.gridy = 3;
        painelCentral.add(new JLabel("Telefone:"), gbc);
        
        txtTelefone = new JTextField(20);
        gbc.gridx = 1;
        painelCentral.add(txtTelefone, gbc);
        
        // Endereço
        gbc.gridx = 0;
        gbc.gridy = 4;
        painelCentral.add(new JLabel("Endereço:"), gbc);
        
        txtEndereco = new JTextField(20);
        gbc.gridx = 1;
        painelCentral.add(txtEndereco, gbc);
        
        // Tipo
        gbc.gridx = 0;
        gbc.gridy = 5;
        painelCentral.add(new JLabel("Tipo:"), gbc);
        
        String[] tipos = {"Aluno", "Professor", "Funcionário", "Visitante"};
        cmbTipo = new JComboBox<>(tipos);
        gbc.gridx = 1;
        painelCentral.add(cmbTipo, gbc);
        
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
                salvarUsuario();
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
    
    private void salvarUsuario() {
        // Validação dos campos
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o nome do usuário!");
            txtNome.requestFocus();
            return;
        }
        
        if (txtCpf.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o CPF!");
            txtCpf.requestFocus();
            return;
        }
        
        if (txtEmail.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o email!");
            txtEmail.requestFocus();
            return;
        }
        
        // Criar objeto Usuario
        Usuario usuario = new Usuario();
        usuario.setNome(txtNome.getText());
        usuario.setCpf(txtCpf.getText());
        usuario.setEmail(txtEmail.getText());
        usuario.setTelefone(txtTelefone.getText());
        usuario.setEndereco(txtEndereco.getText());
        usuario.setTipo((String) cmbTipo.getSelectedItem());
        
        // Salvar usando Controller (simulação sem banco de dados)
        if (usuarioController.inserir(usuario)) {
            JOptionPane.showMessageDialog(this, 
                "✅ Usuário cadastrado com sucesso!\n\n" +
                "Nome: " + usuario.getNome() + "\n" +
                "CPF: " + usuario.getCpf() + "\n" +
                "Tipo: " + usuario.getTipo() + "\n\n" +
                "Nota: Dados salvos temporariamente (sem banco de dados)");
            limparCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar usuário!");
        }
    }
    
    private void limparCampos() {
        txtNome.setText("");
        txtCpf.setText("");
        txtEmail.setText("");
        txtTelefone.setText("");
        txtEndereco.setText("");
        cmbTipo.setSelectedIndex(0);
        txtNome.requestFocus();
    }
}
