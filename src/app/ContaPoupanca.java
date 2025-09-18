package app;

public class ContaPoupanca extends Conta {
	public ContaPoupanca(Cliente cliente, double saldo) {
		super(cliente, saldo);
	}

	@Override
	public boolean sacar(double valor) {
		if (saldo >= valor) {
			saldo -= valor;
			return true;
		}
		return false;
	}
}
