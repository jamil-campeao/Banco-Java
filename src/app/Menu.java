package app;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Menu extends JFrame {
	public static Banco banco = new Banco();

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Menu frame = new Menu();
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
	public Menu() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnNewMenu = new JMenu("Arquivo");
		menuBar.add(mnNewMenu);

		JMenuItem mntmNewMenuItem = new JMenuItem("Sair");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		mnNewMenu.add(mntmNewMenuItem);

		JMenu mnNewMenu_1 = new JMenu("Cliente");
		menuBar.add(mnNewMenu_1);

		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Criar Cliente");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CadCliente cadClienteFrame = new CadCliente();
				cadClienteFrame.setVisible(true);
			}
		});
		mnNewMenu_1.add(mntmNewMenuItem_1);

		JMenuItem mntmListarClientes = new JMenuItem("Listar Clientes");
		mntmListarClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListaCliente listaClienteFrame = new ListaCliente();
				listaClienteFrame.setVisible(true);
			}
		});
		mnNewMenu_1.add(mntmListarClientes);

		JMenuItem mntmAtualizarCliente = new JMenuItem("Atualizar Cliente");
		mntmAtualizarCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AtualizaCliente atualizaClienteFrame = new AtualizaCliente();
				atualizaClienteFrame.setVisible(true);
			}
		});
		mnNewMenu_1.add(mntmAtualizarCliente);

		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Excluir Cliente");
		mnNewMenu_1.add(mntmNewMenuItem_2);

		JMenu mnConta = new JMenu("Conta");
		menuBar.add(mnConta);

		JMenuItem mntmCriarContaCorrente = new JMenuItem("Criar Conta Corrente");
		mntmCriarContaCorrente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FormularioConta formularioContaFrame = new FormularioConta();
				formularioContaFrame.setVisible(true);
			}
		});
		mnConta.add(mntmCriarContaCorrente);

		JMenuItem mntmCriarContaPoupana = new JMenuItem("Criar Conta Poupança");
		mntmCriarContaPoupana.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FormularioConta formularioContaFrame = new FormularioConta();
				formularioContaFrame.setVisible(true);
			}
		});
		mnConta.add(mntmCriarContaPoupana);

		JMenuItem mntmCriarContaSalrio = new JMenuItem("Criar Conta Salário");
		mntmCriarContaSalrio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FormularioConta formularioContaFrame = new FormularioConta();
				formularioContaFrame.setVisible(true);
			}
		});
		mnConta.add(mntmCriarContaSalrio);

		JMenuItem mntmListarContas = new JMenuItem("Listar Contas");
		mntmListarContas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListaConta listaConta = new ListaConta();
				listaConta.setVisible(true);
			}
		});
		mnConta.add(mntmListarContas);

		JMenu mnOperaes = new JMenu("Operações");
		menuBar.add(mnOperaes);

		JMenuItem mntmSaque = new JMenuItem("Saque");
		mntmSaque.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FormularioOperacoes formularioOperacoes = new FormularioOperacoes(banco);
				formularioOperacoes.setVisible(true);
			}
		});
		mnOperaes.add(mntmSaque);

		JMenuItem mntmDepsito = new JMenuItem("Depósito");
		mntmDepsito.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FormularioOperacoes formularioOperacoes = new FormularioOperacoes(banco);
				formularioOperacoes.setVisible(true);
			}
		});
		mnOperaes.add(mntmDepsito);

		JMenuItem mntmTransferncia = new JMenuItem("Transferência");
		mntmTransferncia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FormularioOperacoes formularioOperacoes = new FormularioOperacoes(banco);
				formularioOperacoes.setVisible(true);
			}
		});
		mnOperaes.add(mntmTransferncia);

		JMenuItem mntmCreditarSalrio = new JMenuItem("Creditar Salário");
		mntmCreditarSalrio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FormularioOperacoes formularioOperacoes = new FormularioOperacoes(banco);
				formularioOperacoes.setVisible(true);
			}
		});
		mnOperaes.add(mntmCreditarSalrio);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

	}

}
