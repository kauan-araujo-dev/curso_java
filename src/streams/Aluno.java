package streams;

import java.util.Objects;

public class Aluno {
	public String nome;
	public double nota;
	public double frequencia;
	public boolean bomComportamento;
	
	public Aluno(String nome, double nota, double frequencia) {
		this.nome = nome;
		this.nota = nota;
		this.frequencia = frequencia;
	}
	public Aluno(String nome, double nota) {
		this(nome, nota, true);
		
	}
	
	public Aluno(String nome, double nota, boolean bomComportamento) {
		this.nome = nome;
		this.nota = nota;
		this.bomComportamento = bomComportamento;
	}
	
	
	public String toString() {
		return nome + " tem nota:  " + nota;
	}
	@Override
	public int hashCode() {
		return Objects.hash(bomComportamento, frequencia, nome, nota);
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
		return bomComportamento == other.bomComportamento
				&& Double.doubleToLongBits(frequencia) == Double.doubleToLongBits(other.frequencia)
				&& Objects.equals(nome, other.nome)
				&& Double.doubleToLongBits(nota) == Double.doubleToLongBits(other.nota);
	}
	
	
	
	
	
}
