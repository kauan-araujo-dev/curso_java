package generics;

public class CaixaTeste {

	public static void main(String[] args) {
		Caixa<String> caixaA = new Caixa();
		caixaA.guardar("Valor textual");
		System.out.println(caixaA.abrir());
		
		Caixa <Double> caixaB = new Caixa<Double>();
		caixaB.guardar(3.4);
		Double coisa = caixaB.abrir();
		System.out.println(coisa);
	}

}
