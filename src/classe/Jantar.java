package classe;

public class Jantar {

	public static void main(String[] args) {
		Comida arroz = new Comida("Arroz", 0.200);
		Comida feijao = new Comida("Feijão", 0.700);
		
		Pessoa pessoa1 = new Pessoa("João", 90);
		System.out.println(pessoa1.nome + ": " + pessoa1.peso);
		pessoa1.comer(feijao);
		System.out.println(pessoa1.nome + ": " + pessoa1.peso);
		
		Pessoa pessoa2 = new Pessoa("Pedro", 70);
		
		System.out.println(pessoa2.nome + ": " + pessoa2.peso);
		pessoa2.comer(feijao);
		pessoa2.comer(arroz);
		System.out.println(pessoa2.nome + ": " + pessoa2.peso);
	}

}
