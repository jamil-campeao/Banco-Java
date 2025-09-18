package app;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Label;
import java.awt.TextField;

public class DeletaCliente extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeletaCliente frame = new DeletaCliente();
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
	public DeletaCliente() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		Label lbCPF = new Label("CPF");
		lbCPF.setBounds(103, 70, 37, 21);
		contentPane.add(lbCPF);
		
		TextField tfCPF1 = new TextField();
		tfCPF1.setBounds(153, 70, 179, 19);
		contentPane.add(tfCPF1);
		
		Label lbCPF_1 = new Label("Digite o CPF do cliente que deseja deletar");
		lbCPF_1.setAlignment(Label.CENTER);
		lbCPF_1.setBounds(10, 25, 412, 21);
		contentPane.add(lbCPF_1);
		
		JButton btnDeletar = new JButton("Deletar ");
		btnDeletar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String r = Menu.banco.excluirCliente(tfCPF1.getText());
				JOptionPane.showMessageDialog(DeletaCliente.this, r, "Informação", JOptionPane.INFORMATION_MESSAGE);
				tfCPF1.setText("");
				
			}
		});
		
		btnDeletar.setBounds(50, 208, 117, 25);
		contentPane.add(btnDeletar);

	}

}
