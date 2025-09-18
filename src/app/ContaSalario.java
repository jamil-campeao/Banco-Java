package app;

public class ContaSalario extends Conta {
	public ContaSalario(Cliente cliente, double saldo) {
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

	@Override
	public boolean podeReceberTransferencia() {
		return false;
	}

	public void creditarSalario(double valor) {
		depositar(valor);
	}
}
