package app;

public class Cliente {
	private String nome;
	private String cpf;
	private String telefone;

	public Cliente(String cpf, String nome, String telefone) {
		this.nome = nome;
		this.cpf = cpf;
		this.telefone = telefone;
	}

	public String getCpf() {
		return cpf;
	}
	
	public String getNome() {
		return nome;
	}

	public void atualizarDados(String novoNome, String novoCpf, String novoTelefone) {
		this.nome = novoNome;
		this.cpf = novoCpf;
		this.telefone = novoTelefone;
	}

	public String mostrarDados() {
		return "Nome: " + nome + "\nCPF: " + cpf + "\nTelefone: " + telefone;
	}
}
