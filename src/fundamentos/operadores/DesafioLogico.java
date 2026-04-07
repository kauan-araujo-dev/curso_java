package fundamentos.operadores;

public class DesafioLogico {
	public static void main(String[] args) {
		boolean trabalhoQuinta = false;
		boolean trabalhoTerca = false;
		boolean tv50 = trabalhoQuinta && trabalhoTerca;
		boolean tv32 = trabalhoQuinta ^ trabalhoTerca;
		boolean sorvete = trabalhoQuinta || trabalhoTerca;
		boolean naoTomouSorvete = !sorvete;
		
		System.out.println("TV 50: " + tv50);
		System.out.println("TV 32: " + tv32);
		System.out.println("TV 32: " + tv32);
		System.out.println("Sorvete: " + sorvete);
		System.out.println("Não tomou sorvete: " + naoTomouSorvete);
		
	}
}
