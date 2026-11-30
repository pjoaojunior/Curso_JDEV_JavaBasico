package br.com.jdev.javabasico.classes;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.swing.JOptionPane;

public class Aluno {
	private String nome;
	private String dtNascimento;
	private String registroGeral;
	private String numeroCpf;
	private String nomeMae;
	private String nomePai;
	private String dtMatricula;
	private String nomeEscola;
	private String serieMatriculado;
	private String genero;
	private int idade;
	private boolean acessoPermitido = false;
	private String senha = "admin";

	Disciplina disciplina = new Disciplina();

	/*
	 * Criação do atributo disciplina do tipo ArrayList dentro da Classe aluno,
	 * criando uma Relação 1:N
	 */
	private List<Disciplina> disciplinas = new ArrayList<Disciplina>();

	public List<Disciplina> getDisciplinas() {
		return disciplinas;
	}

	public void setDisciplinas(List<Disciplina> disciplinas) {
		this.disciplinas = disciplinas;
	}

	public Aluno() {
		super();
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDtNascimento() {
		return dtNascimento;
	}

	public void setDtNascimento(String dtNascimento) {
		this.dtNascimento = dtNascimento;
	}

	public String getRegistroGeral() {
		return registroGeral;
	}

	public void setRegistroGeral(String registroGeral) {
		this.registroGeral = registroGeral;
	}

	public String getNumeroCpf() {
		return numeroCpf;
	}

	public void setNumeroCpf(String numeroCpf) {
		this.numeroCpf = numeroCpf;
	}

	public String getNomeMae() {
		return nomeMae;
	}

	public void setNomeMae(String nomeMae) {
		this.nomeMae = nomeMae;
	}

	public String getNomePai() {
		return nomePai;
	}

	public void setNomePai(String nomePai) {
		this.nomePai = nomePai;
	}

	public String getDtMatricula() {
		return dtMatricula;
	}

	public void setDtMatricula(String dtMatricula) {
		this.dtMatricula = dtMatricula;
	}

	public String getNomeEscola() {
		return nomeEscola;
	}

	public void setNomeEscola(String nomeEscola) {
		this.nomeEscola = nomeEscola;
	}

	public String getSerieMatriculado() {
		return serieMatriculado;
	}

	public void setSerieMatriculado(String serieMatriculado) {
		this.serieMatriculado = serieMatriculado;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public boolean isAcessoPermitido() {
		return acessoPermitido;
	}

	public void setAcessoPermitido(boolean acessoPermitido) {
		this.acessoPermitido = acessoPermitido;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nome, numeroCpf);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Aluno other = (Aluno) obj;
		return Objects.equals(nome, other.nome) && Objects.equals(numeroCpf, other.numeroCpf);
	}

	public double calcMedia() {
		double somaNotas = 0.0;

		if (disciplinas.isEmpty()) {
			return 0.0;
		}
		for (Disciplina disciplina : disciplinas) {
			somaNotas += disciplina.getNota();
		}
		return somaNotas / disciplinas.size();
	}

	public void aprovado() {
		if (calcMedia() >= 50) {
			if (calcMedia() >= 70) {
				JOptionPane.showMessageDialog(null, "Média do aluno: " + calcMedia() + ": Aprovado");
			} else {
				JOptionPane.showMessageDialog(null, "Média do aluno: " + calcMedia() + ": Recuperação");
			}
		} else {
			JOptionPane.showMessageDialog(null, "Média do aluno: " + calcMedia() + ": Reprovado");
		}
	}

	public String aprovado2() {
		double media = this.calcMedia();
		String status;
		if (media >= 50) {
			if (media >= 70) {
				return  "Aluno Aprovado";
			
			} else {
				return "Aluno Aprovado";
			}
		} else {
			return "Aluno Reprovado";
		}
	}

	@Override
	public String toString() {

		StringBuilder sb = new StringBuilder();

		sb.append("Aluno: ").append(this.nome);
		sb.append("\nCPF: ").append(this.numeroCpf);
		sb.append("\n\nDisciplinas:\n");

		for (Disciplina disciplina : this.disciplinas) {

			sb.append("  - ").append(disciplina.getDisciplina()).append(" | Nota: ").append(disciplina.getNota())
					.append("\n");
		}
		sb.append("\nMédia geral: ").append(calcMedia());

		return sb.toString();
	}

}
