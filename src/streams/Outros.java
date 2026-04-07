package streams;

import java.util.Arrays;
import java.util.List;

public class Outros {

	public static void main(String[] args) {
		Aluno a1 = new Aluno("Ana", 7.8);
		Aluno a2 = new Aluno("Weber", 10);
		Aluno a3 = new Aluno("Pedro", 5);
		Aluno a4 = new Aluno("Ana", 7.8);
		Aluno a5 = new Aluno("Weber", 10);
		Aluno a6  = new Aluno("Pedro", 5);
		
		List<Aluno> lista = Arrays.asList(a1, a2, a3, a4, a5, a6);
		
		lista.stream().distinct().skip(2).limit(2).forEach(System.out::println);
		System.out.println();
		lista.stream().distinct().takeWhile(a -> a.nota >= 7).forEach(System.out::println);
	
	}

}
