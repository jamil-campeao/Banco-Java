package app;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Banco banco = new Banco();
		Scanner sc = new Scanner(System.in);
		int opcao;
		String nome, cpf, telefone;
		double saldo, limite;
		int numeroContaOrigem, numeroContaDestino;
		double valor;
		do {
			System.out.println("\n--- Menu ---");
			System.out.println("1. Criar Cliente");
			System.out.println("2. Listar Clientes");
			System.out.println("3. Atualizar Cliente");
			System.out.println("4. Excluir Cliente");
			System.out.println("5. Criar Conta Corrente");
			System.out.println("6. Criar Conta Poupança");
			System.out.println("7. Criar Conta Salário");
			System.out.println("8. Listar Contas");
			System.out.println("9. Realizar Saque");
			System.out.println("10. Realizar Depósito");
			System.out.println("11. Creditar Salário");
			System.out.println("12. Realizar Transferência");
			System.out.println("13. Sair");
			System.out.print("Escolha uma opção: ");
			opcao = sc.nextInt();
			sc.nextLine(); // Consume newline
			switch (opcao) {
			case 1:
				System.out.print("CPF: ");
				cpf = sc.nextLine();
				System.out.print("Nome: ");
				nome = sc.nextLine();
				System.out.print("Telefone: ");
				telefone = sc.nextLine();
				System.out.println(banco.criarCliente(cpf, nome, telefone));
				break;
			case 2:
				System.out.println(banco.listarClientes());
				break;
			case 3:
				System.out.print("CPF do cliente a atualizar: ");
				cpf = sc.nextLine();
				System.out.print("Novo nome: ");
				nome = sc.nextLine();
				System.out.print("Novo CPF: ");
				String novoCpf = sc.nextLine();
				System.out.print("Novo telefone: ");
				telefone = sc.nextLine();
				System.out.println(banco.atualizarCliente(cpf, nome, novoCpf, telefone));
				break;
			case 4:
				System.out.print("CPF do cliente a excluir: ");
				cpf = sc.nextLine();
				System.out.println(banco.excluirCliente(cpf));
				break;
			case 5:
				System.out.print("CPF do cliente: ");
				cpf = sc.nextLine();
				System.out.print("Saldo inicial: ");
				saldo = sc.nextDouble();
				System.out.print("Limite do cheque especial: ");
				limite = sc.nextDouble();
				System.out.println(banco.criarContaCorrente(cpf, saldo, limite));
				break;
			case 6:
				System.out.print("CPF do cliente: ");
				cpf = sc.nextLine();
				System.out.print("Saldo inicial: ");
				saldo = sc.nextDouble();
				System.out.println(banco.criarContaPoupanca(cpf, saldo));
				break;
			case 7:
				System.out.print("CPF do cliente: ");
				cpf = sc.nextLine();
				System.out.print("Saldo inicial: ");
				saldo = sc.nextDouble();
				System.out.println(banco.criarContaSalario(cpf, saldo));
				break;
			case 8:
				System.out.println(banco.listarContas());
				break;
			case 9:
				System.out.print("Número da conta: ");
				numeroContaOrigem = sc.nextInt();
				System.out.print("Valor do saque: ");
				valor = sc.nextDouble();
				System.out.println(banco.realizarSaque(numeroContaOrigem, valor));
				break;
			case 10:
				System.out.print("Número da conta: ");
				numeroContaOrigem = sc.nextInt();
				System.out.print("Valor do depósito: ");
				valor = sc.nextDouble();
				System.out.println(banco.realizarDeposito(numeroContaOrigem, valor));
				break;
			case 11:
				System.out.print("Número da conta salário: ");
				numeroContaOrigem = sc.nextInt();
				System.out.print("Valor do salário: ");
				valor = sc.nextDouble();
				System.out.println(banco.creditarSalario(numeroContaOrigem, valor));
				break;
			case 12:
				System.out.print("Número da conta de origem: ");
				numeroContaOrigem = sc.nextInt();
				System.out.print("Número da conta de destino: ");
				numeroContaDestino = sc.nextInt();
				System.out.print("Valor da transferência: ");
				valor = sc.nextDouble();
				Conta contaOrigem = banco.buscarContaPorNumero(numeroContaOrigem);
				Conta contaDestino = banco.buscarContaPorNumero(numeroContaDestino);
				System.out.println(banco.realizarTransferencia(contaOrigem, contaDestino, valor));
				break;
			case 13:
				System.out.println("Saindo...");
				break;
			default:
				System.out.println("Opção inválida!");
				break;
			}
		} while (opcao != 13);
		sc.close();
	}
}