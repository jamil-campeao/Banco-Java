package app;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Label;
import java.awt.TextField;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JButton;

public class CadCliente extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadCliente frame = new CadCliente();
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
	public CadCliente() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		Label lbCPF = new Label("CPF");
		lbCPF.setBounds(67, 22, 37, 21);
		contentPane.add(lbCPF);

		Label lbNome = new Label("Nome");
		lbNome.setBounds(67, 58, 44, 21);
		contentPane.add(lbNome);

		Label lbFone = new Label("Fone");
		lbFone.setBounds(67, 94, 44, 21);
		contentPane.add(lbFone);

		TextField tfCPF = new TextField();
		tfCPF.setBounds(117, 22, 179, 19);
		contentPane.add(tfCPF);

		TextField tfNome = new TextField();
		tfNome.setBounds(117, 58, 179, 19);
		contentPane.add(tfNome);

		TextField tfFone = new TextField();
		tfFone.setBounds(117, 94, 179, 19);
		contentPane.add(tfFone);

		Button btSalvar = new Button("OK");
		btSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String r = Menu.banco.criarCliente(tfCPF.getText(), tfNome.getText(), tfFone.getText());
				JOptionPane.showMessageDialog(CadCliente.this, r, "Informação", JOptionPane.INFORMATION_MESSAGE);
				tfNome.setText("");
				tfCPF.setText("");
				tfFone.setText("");
				tfCPF.hasFocus();
			}
		});
		btSalvar.setBounds(67, 153, 86, 23);
		contentPane.add(btSalvar);

	}
}
