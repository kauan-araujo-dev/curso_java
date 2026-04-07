package fundamentos.operadores;

public class DesafioAritimeticos {

	public static void main(String[] args) {
		double cimaEsquerda = Math.pow((6 * (3 + 2)), 2);
		double esquerda = cimaEsquerda / (3 * 2);
		
		double cimaDireita = (1 - 5) * (2 - 7);
		double direita = Math.pow(cimaDireita / 2, 2);
		
		double cima = Math.pow((esquerda - direita), 3);
		
		double resultado = cima / Math.pow(10, 3);
		
		System.out.println(resultado);
		
		
	}

}
