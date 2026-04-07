package generics;

public class ParTeste {

	public static void main(String[] args) {
		Pares<Integer, String> resultadoConcurso = new Pares<>();
		
		resultadoConcurso.adicionar(1, "Maria");
		resultadoConcurso.adicionar(1, "Gui");
		resultadoConcurso.adicionar(2, "Rafael");
		
		System.out.println(resultadoConcurso.getValor(1));
	}

}
