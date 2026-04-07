package streams;

import java.util.Arrays;
import java.util.List;

public class DesafioFilter {
	public static void main(String[] args) {
		Aluno a1 = new Aluno("Ana", 7.8, 0.75);
		Aluno a2 = new Aluno("Weber", 10, 0.6);
		Aluno a3 = new Aluno("Pedro", 5, 0.9);
		
		List<Aluno> lista = Arrays.asList(a1, a2, a3);
		
		lista.stream().filter(a -> a.nota > 6).filter(a -> a.frequencia >= 0.75).map(a -> "Parabens " + a.nome ).forEach(System.out::println);
	}
}
