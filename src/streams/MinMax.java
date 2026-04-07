package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MinMax {

	public static void main(String[] args) {
		Aluno a1 = new Aluno("Ana", 7.8);
		Aluno a2 = new Aluno("Weber", 10);
		Aluno a3 = new Aluno("Pedro", 5);
		
		List<Aluno> lista = Arrays.asList(a1, a2, a3);
		
		Comparator<Aluno> melhorNota = (aluno1, aluno2) -> {
			if(aluno1.nota > aluno2.nota) return 1;
			if(aluno1.nota < aluno2.nota) return -1;
			return 0;
		};
		System.out.println(lista.stream().min(melhorNota).get());
	}

}
