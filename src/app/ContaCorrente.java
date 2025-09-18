package app;

public class ContaCorrente extends Conta {
	private double limiteChequeEspecial;

	public ContaCorrente(Cliente cliente, double saldo, double limiteChequeEspecial) {
		super(cliente, saldo);
		this.limiteChequeEspecial = limiteChequeEspecial;
	}

	@Override
	public boolean sacar(double valor) {
		if (saldo + limiteChequeEspecial >= valor) {
			saldo -= valor;
			return true;
		}
		return false;
	}
}
