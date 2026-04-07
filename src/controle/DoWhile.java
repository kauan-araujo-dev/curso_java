package controle;

import java.util.Scanner;

public class DoWhile {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		String texto = "sair";
		do{
			
			System.out.print("Digite um texto: ");
			texto = ler.nextLine();
		}while(!texto.equalsIgnoreCase("sair"));
		System.out.println("Sair");
	}

}
