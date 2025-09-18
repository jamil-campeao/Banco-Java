package app;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class FormularioConta extends JFrame {

    private static final long serialVersionUID = 1L;
    private JComboBox<String> comboTipoConta;
    private JTextField txtNomeCliente;
    private JTextField txtCpfCliente;
    private JTextField txtSaldoInicial;
    private JTextField txtLimiteChequeEspecial;
    private JLabel lblLimiteChequeEspecial;
    private JButton btnCriarConta;
    private JTextField txtTelefoneCliente;

    public FormularioConta() {
        setTitle("Criar Nova Conta Bancária");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(591, 274);
        setLocationRelativeTo(null);

        JPanel contentPane = (JPanel) getContentPane();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTipoConta = new JLabel("Tipo de Conta:");
        lblTipoConta.setBounds(0, 0, 0, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        getContentPane().setLayout(null);
        contentPane.add(lblTipoConta);

        String[] tiposDeConta = { "Conta Corrente", "Conta Poupança", "Conta Salário" };
        comboTipoConta = new JComboBox<>(tiposDeConta);
        comboTipoConta.setBounds(40, 185, 168, 24);
        gbc.gridx = 1;
        gbc.gridy = 0;
        contentPane.add(comboTipoConta);
        
        JLabel lblNomeCliente = new JLabel("Nome do Cliente:");
        lblNomeCliente.setBounds(19, 23, 121, 15);
        gbc.gridx = 0;
        gbc.gridy = 1;
        contentPane.add(lblNomeCliente);

        txtNomeCliente = new JTextField(20);
        txtNomeCliente.setBounds(158, 21, 196, 19);
        gbc.gridx = 1;
        gbc.gridy = 1;
        contentPane.add(txtNomeCliente);
        
        JLabel lblCpfCliente = new JLabel("CPF do Cliente:");
        lblCpfCliente.setBounds(19, 50, 107, 15);
        gbc.gridx = 0;
        gbc.gridy = 2;
        contentPane.add(lblCpfCliente);

        txtCpfCliente = new JTextField(20);
        txtCpfCliente.setBounds(144, 50, 168, 19);
        gbc.gridx = 1;
        gbc.gridy = 2;
        contentPane.add(txtCpfCliente);

        JLabel lblSaldoInicial = new JLabel("Saldo Inicial:");
        lblSaldoInicial.setBounds(19, 119, 90, 15);
        gbc.gridx = 0;
        gbc.gridy = 3;
        contentPane.add(lblSaldoInicial);

        txtSaldoInicial = new JTextField(20);
        txtSaldoInicial.setBounds(127, 117, 121, 19);
        gbc.gridx = 1;
        gbc.gridy = 3;
        contentPane.add(txtSaldoInicial);

        lblLimiteChequeEspecial = new JLabel("Limite Cheque Especial:");
        lblLimiteChequeEspecial.setBounds(19, 146, 168, 15);
        gbc.gridx = 0;
        gbc.gridy = 4;
        contentPane.add(lblLimiteChequeEspecial);

        txtLimiteChequeEspecial = new JTextField(20);
        txtLimiteChequeEspecial.setBounds(194, 144, 138, 19);
        gbc.gridx = 1;
        gbc.gridy = 4;
        contentPane.add(txtLimiteChequeEspecial);
        
        btnCriarConta = new JButton("Criar Conta");
        btnCriarConta.setBounds(240, 185, 114, 25);
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.fill = GridBagConstraints.NONE; 
        gbc.anchor = GridBagConstraints.EAST; 
        contentPane.add(btnCriarConta);
        
        JLabel lblTelefoneDoCliente = new JLabel("Telefone:");
        lblTelefoneDoCliente.setBounds(19, 77, 107, 15);
        getContentPane().add(lblTelefoneDoCliente);
        
        txtTelefoneCliente = new JTextField(20);
        txtTelefoneCliente.setBounds(103, 77, 168, 19);
        getContentPane().add(txtTelefoneCliente);


        comboTipoConta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarVisibilidadeCampos();
            }
        });
        

        btnCriarConta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                criarConta();
            }
        });

        atualizarVisibilidadeCampos();
    }
    

    private void atualizarVisibilidadeCampos() {
        String tipoSelecionado = (String) comboTipoConta.getSelectedItem();
        boolean isContaCorrente = "Conta Corrente".equals(tipoSelecionado);
       
        lblLimiteChequeEspecial.setVisible(isContaCorrente);
        txtLimiteChequeEspecial.setVisible(isContaCorrente);
    }

    private void criarConta() {
        try {

            String tipoConta = (String) comboTipoConta.getSelectedItem();
            String nome = txtNomeCliente.getText();
            String cpf = txtCpfCliente.getText();
            String telefone = txtTelefoneCliente.getText();
            double saldo = Double.parseDouble(txtSaldoInicial.getText());
            

            if (nome.isEmpty() || cpf.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nome e CPF são obrigatórios.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Cliente cliente = new Cliente(nome, cpf, telefone);
            Conta novaConta = null;
            String mensagem = null;
            

            switch(tipoConta) {
                case "Conta Corrente":
                    double limite = Double.parseDouble(txtLimiteChequeEspecial.getText());
                    mensagem = Menu.banco.criarContaCorrente(cpf, saldo, limite);
                    break;
                case "Conta Poupança":
                	mensagem = Menu.banco.criarContaPoupanca(cpf, saldo);
                    break;
                case "Conta Salário":
                    mensagem = Menu.banco.criarContaSalario(cpf, saldo);
                    break;
            }
            		
            if (mensagem != null) {
                JOptionPane.showMessageDialog(this, mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                limparCampos();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, insira valores numéricos válidos para saldo e limite.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limparCampos() {
        txtNomeCliente.setText("");
        txtCpfCliente.setText("");
        txtSaldoInicial.setText("");
        txtLimiteChequeEspecial.setText("");
        txtTelefoneCliente.setText("");
    }
}

