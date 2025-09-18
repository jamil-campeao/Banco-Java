package app;

import java.util.ArrayList;

public class Banco {
	private ArrayList<Cliente> clientes = new ArrayList<>();
	private ArrayList<Conta> contas = new ArrayList<>();

	public String criarCliente(String cpf, String nome, String telefone) {
		if (buscarClientePorCpf(cpf) == null) {
			Cliente cliente = new Cliente(cpf, nome, telefone);
			clientes.add(cliente);
			return "Cliente criado com sucesso!";
		} else
			return "Cliente já existe!";
	}

	public String listarClientes() {
		StringBuilder sb = new StringBuilder();
		for (Cliente cliente : clientes) {
			sb.append(cliente.mostrarDados()).append("\n---------------\n");
		}
		return sb.toString();
	}

	public String atualizarCliente(String cpfAntigo, String novoNome, String novoCpf, String novoTelefone) {
		for (Cliente cliente : clientes) {
			if (cliente.getCpf().equals(cpfAntigo)) {
				cliente.atualizarDados(novoNome, novoCpf, novoTelefone);
				return "Cliente atualizado com sucesso!";
			}
		}
		return "Cliente com CPF " + cpfAntigo + " não encontrado.";
	}

	public String excluirCliente(String cpf) {
		boolean removido = clientes.removeIf(cliente -> cliente.getCpf().equals(cpf));
		return removido ? "Cliente excluído com sucesso!" : "Cliente com CPF " + cpf + " não encontrado.";
	}

	public String criarContaCorrente(String cpf, double saldo, double limite) {
		Cliente cliente = buscarClientePorCpf(cpf);
		if (cliente != null) {
			Conta conta = new ContaCorrente(cliente, saldo, limite);
			contas.add(conta);
			return "Conta Corrente criada com sucesso! Número da conta: " + conta.getNumeroConta();
		}
		return "Cliente não encontrado.";
	}

	public String criarContaPoupanca(String cpf, double saldo) {
		Cliente cliente = buscarClientePorCpf(cpf);
		if (cliente != null) {
			Conta conta = new ContaPoupanca(cliente, saldo);
			contas.add(conta);
			return "Conta Poupança criada com sucesso! Número da conta: " + conta.getNumeroConta();
		}
		return "Cliente não encontrado.";
	}

	public String criarContaSalario(String cpf, double saldo) {
		Cliente cliente = buscarClientePorCpf(cpf);
		if (cliente != null) {
			Conta conta = new ContaSalario(cliente, saldo);
			contas.add(conta);
			return "Conta Salário criada com sucesso! Número da conta: " + conta.getNumeroConta();
		}
		return "Cliente não encontrado.";
	}

	public String listarContas() {
		StringBuilder sb = new StringBuilder();
		for (Conta conta : contas) {
			sb.append(conta.mostrarConta()).append("\n---------------\n");
		}
		return sb.toString();
	}

	public Cliente buscarClientePorCpf(String cpf) {
		for (Cliente cliente : clientes) {
			if (cliente.getCpf().equals(cpf)) {
				return cliente;
			}
		}
		return null;
	}

	public Conta buscarContaPorNumero(int numeroConta) {
		for (Conta conta : contas) {
			if (conta.getNumeroConta() == numeroConta) {
				return conta;
			}
		}
		return null;
	}

	public String realizarSaque(int numeroConta, double valor) {
		Conta conta = buscarContaPorNumero(numeroConta);
		if (conta != null && conta.sacar(valor)) {
			return "Saque de R$ " + valor + " realizado com sucesso!";
		}
		return "Falha ao realizar saque. Saldo insuficiente ou conta inválida.";
	}

	public String realizarDeposito(int numeroConta, double valor) {
		Conta conta = buscarContaPorNumero(numeroConta);
		if (conta != null) {
			conta.depositar(valor);
			return "Depósito de R$ " + valor + " realizado com sucesso!";
		}
		return "Conta não encontrada.";
	}

	public String realizarTransferencia(Conta contaOrigem, Conta contaDestino, double valor) {
		if (!contaDestino.podeReceberTransferencia()) {
			return "Conta de destino não pode receber transferência.";
		}

		if (contaOrigem.sacar(valor)) {
			contaDestino.depositar(valor);
			return "Transferência de R$ " + valor + " realizada com sucesso!";
		}
		return "Falha na transferência. Saldo insuficiente na conta de origem.";
	}

	public String creditarSalario(int numeroConta, double valor) {
		Conta conta = buscarContaPorNumero(numeroConta);
		if (conta instanceof ContaSalario) {
			((ContaSalario) conta).creditarSalario(valor);
			return "Salário de R$ " + valor + " creditado com sucesso!";
		}
		return "Conta não é uma Conta Salário.";
	}
}
