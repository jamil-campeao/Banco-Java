package app;

public abstract class Conta {
	protected Cliente cliente;
	protected double saldo;
	protected int numeroConta;
	private static int contadorContas = 0;

	public Conta(Cliente cliente, double saldo) {
		this.cliente = cliente;
		this.saldo = saldo;
		this.numeroConta = ++contadorContas;
	}

	public int getNumeroConta() {
		return numeroConta;
	}

	public abstract boolean sacar(double valor);

	public void depositar(double valor) {
		saldo += valor;
	}

	public double getSaldo() {
		return saldo;
	}

	public boolean podeReceberTransferencia() {
		return true;
	}

	public String mostrarConta() {
		return "Número da conta: " + numeroConta + "\nSaldo: R$ " + saldo;
	}
}