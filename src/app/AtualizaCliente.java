package app;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Label;
import java.awt.TextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AtualizaCliente extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AtualizaCliente frame = new AtualizaCliente();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AtualizaCliente() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		Label lbCPF = new Label("CPF");
		lbCPF.setBounds(108, 85, 37, 21);
		contentPane.add(lbCPF);
		
		TextField tfCPF = new TextField();
		tfCPF.setBounds(158, 85, 179, 19);
		contentPane.add(tfCPF);
		
		Label lbNome = new Label("Nome");
		lbNome.setBounds(108, 121, 44, 21);
		contentPane.add(lbNome);
		
		TextField tfNome = new TextField();
		tfNome.setBounds(158, 121, 179, 19);
		contentPane.add(tfNome);
		
		Label lbFone = new Label("Fone");
		lbFone.setBounds(108, 157, 44, 21);
		contentPane.add(lbFone);
		
		TextField tfFone = new TextField();
		tfFone.setBounds(158, 157, 179, 19);
		contentPane.add(tfFone);
		
		Label lbCPFAntigo = new Label("CPF Antigo");
		lbCPFAntigo.setBounds(47, 47, 98, 21);
		contentPane.add(lbCPFAntigo);
		
		TextField tfCPFAntigo = new TextField();
		tfCPFAntigo.setBounds(158, 47, 179, 19);
		contentPane.add(tfCPFAntigo);
		
		JButton btnAtualizar = new JButton("Atualizar Dados");
		btnAtualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String r = Menu.banco.atualizarCliente(tfCPFAntigo.getText(), tfNome.getText(), tfCPF.getText(), tfFone.getText());
				JOptionPane.showMessageDialog(AtualizaCliente.this, r, "Informação", JOptionPane.INFORMATION_MESSAGE);
				tfNome.setText("");
				tfCPF.setText("");
				tfCPFAntigo.setText("");
				tfFone.setText("");
				tfCPF.hasFocus();
			}
		});
		btnAtualizar.setBounds(28, 203, 168, 25);
		contentPane.add(btnAtualizar);

	}
}
