package fundamentos;

import java.util.Scanner;

public class Console {

	public static void main(String[] args) {
		System.out.print("Bom");
		System.out.print(" dia");
		
		//A quebra de linha é depois da string
		System.out.println("Bom");
		System.out.println("dia");
		System.out.printf("Megasena: %d %d %d", 1, 2, 3);
		System.out.printf("Sálario: %.1f%n", 124.5678);
		
		//Vai monitorar o que entrar pelo teclado
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Digite o seu nome: ");
		String nome = ler.nextLine();
		System.out.println("Digite o seu sobrenome: ");
		String sobrenome = ler.nextLine();
		
		System.out.println("Digite sua idade: ");
		int idade = ler.nextInt();
		
		System.out.printf("%s %s tem %d anos.", nome, sobrenome, idade);
		
		ler.close();
		
		
	}

}
