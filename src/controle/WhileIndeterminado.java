package controle;

import java.util.Scanner;

public class WhileIndeterminado {

	public static void main(String[] args) {
			Scanner ler = new Scanner(System.in);
			
			String texto = "";
			while(!texto.equalsIgnoreCase("sair")) {
				
				System.out.print("Digite um texto: ");
				texto = ler.nextLine();
			}
			
			ler.close();
	}

}
