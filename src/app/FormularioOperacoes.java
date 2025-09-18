package app;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class FormularioOperacoes extends JFrame {

    private static final long serialVersionUID = 1L;
    
    private Banco banco;

    private JComboBox<String> comboTipoOperacao;
    private JLabel lblContaUnica, lblContaOrigem, lblContaDestino, lblValor;
    private JTextField txtContaUnica, txtContaOrigem, txtContaDestino, txtValor;
    private JButton btnExecutar;

    public FormularioOperacoes(Banco banco) {
        this.banco = banco; // Recebe a instância do banco

        setTitle("Realizar Operação Bancária");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(399, 300);
        setLocationRelativeTo(null);

        JPanel contentPane = (JPanel) getContentPane();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;


        JLabel lblTipoOperacao = new JLabel("Operação:");
        lblTipoOperacao.setBounds(0, 0, 0, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        getContentPane().setLayout(null);
        contentPane.add(lblTipoOperacao);

        String[] operacoes = { "Saque", "Depósito", "Transferência", "Creditar Salário" };
        comboTipoOperacao = new JComboBox<>(operacoes);
        comboTipoOperacao.setBounds(30, 163, 146, 24);
        gbc.gridx = 1;
        gbc.gridy = 0;
        contentPane.add(comboTipoOperacao);


        lblContaUnica = new JLabel("Número da Conta:");
        lblContaUnica.setBounds(27, 30, 128, 15);
        gbc.gridx = 0;
        gbc.gridy = 1;
        contentPane.add(lblContaUnica);

        txtContaUnica = new JTextField(20);
        txtContaUnica.setBounds(173, 28, 129, 19);
        gbc.gridx = 1;
        gbc.gridy = 1;
        contentPane.add(txtContaUnica);


        lblContaOrigem = new JLabel("Conta de Origem:");
        lblContaOrigem.setBounds(27, 61, 134, 15);
        gbc.gridx = 0;
        gbc.gridy = 2;
        contentPane.add(lblContaOrigem);

        txtContaOrigem = new JTextField(20);
        txtContaOrigem.setBounds(173, 59, 129, 19);
        gbc.gridx = 1;
        gbc.gridy = 2;
        contentPane.add(txtContaOrigem);
        

        lblContaDestino = new JLabel("Conta de Destino:");
        lblContaDestino.setBounds(27, 87, 128, 15);
        gbc.gridx = 0;
        gbc.gridy = 3;
        contentPane.add(lblContaDestino);

        txtContaDestino = new JTextField(20);
        txtContaDestino.setBounds(171, 85, 131, 19);
        gbc.gridx = 1;
        gbc.gridy = 3;
        contentPane.add(txtContaDestino);


        lblValor = new JLabel("Valor (R$):");
        lblValor.setBounds(27, 114, 73, 15);
        gbc.gridx = 0;
        gbc.gridy = 4;
        contentPane.add(lblValor);

        txtValor = new JTextField(20);
        txtValor.setBounds(106, 112, 196, 19);
        gbc.gridx = 1;
        gbc.gridy = 4;
        contentPane.add(txtValor);


        btnExecutar = new JButton("Executar Operação");
        btnExecutar.setBounds(198, 163, 168, 25);
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        contentPane.add(btnExecutar);
        

        comboTipoOperacao.addActionListener(e -> atualizarVisibilidadeCampos());
        btnExecutar.addActionListener(e -> executarOperacao());
        

        atualizarVisibilidadeCampos();
    }
    
    private void atualizarVisibilidadeCampos() {
        String operacao = (String) comboTipoOperacao.getSelectedItem();
        boolean isTransferencia = "Transferência".equals(operacao);

        lblContaUnica.setVisible(!isTransferencia);
        txtContaUnica.setVisible(!isTransferencia);

        lblContaOrigem.setVisible(isTransferencia);
        txtContaOrigem.setVisible(isTransferencia);
        lblContaDestino.setVisible(isTransferencia);
        txtContaDestino.setVisible(isTransferencia);
    }
    
    private void executarOperacao() {
        String operacao = (String) comboTipoOperacao.getSelectedItem();
        String resultado = "";

        try {
            double valor = Double.parseDouble(txtValor.getText());
            
            switch (operacao) {
                case "Saque": {
                    int numConta = Integer.parseInt(txtContaUnica.getText());
                    resultado = banco.realizarSaque(numConta, valor);
                    break;
                }
                case "Depósito": {
                    int numConta = Integer.parseInt(txtContaUnica.getText());
                    resultado = banco.realizarDeposito(numConta, valor);
                    break;
                }
                case "Creditar Salário": {
                    int numConta = Integer.parseInt(txtContaUnica.getText());
                    resultado = banco.creditarSalario(numConta, valor);
                    break;
                }
                case "Transferência": {
                    int numContaOrigem = Integer.parseInt(txtContaOrigem.getText());
                    int numContaDestino = Integer.parseInt(txtContaDestino.getText());
                    
                    Conta contaOrigem = banco.buscarContaPorNumero(numContaOrigem);
                    Conta contaDestino = banco.buscarContaPorNumero(numContaDestino);
                    
                    if (contaOrigem == null || contaDestino == null) {
                        resultado = "Conta de origem ou destino não encontrada.";
                    } else {
                        resultado = banco.realizarTransferencia(contaOrigem, contaDestino, valor);
                    }
                    break;
                }
            }
            JOptionPane.showMessageDialog(this, resultado, "Resultado da Operação", JOptionPane.INFORMATION_MESSAGE);
            limparCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, insira números válidos nos campos.", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limparCampos() {
        txtContaUnica.setText("");
        txtContaOrigem.setText("");
        txtContaDestino.setText("");
        txtValor.setText("");
    }
}
