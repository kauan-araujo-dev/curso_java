package streams;

import java.util.Arrays;
import java.util.List;

public class Filter {

	public static void main(String[] args) {
		Aluno a1 = new Aluno("Ana", 7.8);
		Aluno a2 = new Aluno("Weber", 8.8);
		Aluno a3 = new Aluno("Pedro", 6.8);
		
		List<Aluno> alunos = Arrays.asList(a1, a2, a3);
		
		alunos.stream().filter(a -> a.nota >= 7).map(a -> a.nome + " Parabens voc~e foi aprovado").forEach(System.out::println);
	}

}
