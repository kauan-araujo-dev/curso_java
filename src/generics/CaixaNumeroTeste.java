package generics;

public class CaixaNumeroTeste {

	public static void main(String[] args) {
		CaixaNumero<Integer> caixaA = new CaixaNumero<>();
		
		caixaA.guardar(12);
		
		System.out.println(caixaA.abrir());
		
	}

}
