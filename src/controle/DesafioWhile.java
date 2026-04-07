package controle;

import java.util.Scanner;

public class DesafioWhile {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double totalNotas = 0;
		int contador = 0;
		double nota = 0;
		while(nota != -1) {
			System.out.println("Digite a nota: ");
			nota = ler.nextDouble();
			if(nota < 0 || nota > 10) {
				if(nota != -1) {
					System.out.println("Nota inválida, digite novamente");
				}
			}else {
				totalNotas += nota;
				contador++;
			}
		}
		
		double media = totalNotas / contador;
		
		System.out.println("A média é: " + media);
	}

}
