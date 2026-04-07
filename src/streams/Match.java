package streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Match {

	public static void main(String[] args) {
		Aluno a1 = new Aluno("Ana", 7.8);
		Aluno a2 = new Aluno("Weber", 10);
		Aluno a3 = new Aluno("Pedro", 5);
		
		List<Aluno> lista = Arrays.asList(a1, a2, a3);
		
		Predicate<Aluno> aprovado = a -> a.nota > 7;
		Predicate<Aluno> reprovado = aprovado.negate();
		
		System.out.println(lista.stream().noneMatch(aprovado));
	}

}
