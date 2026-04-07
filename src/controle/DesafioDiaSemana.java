package controle;

import java.util.Scanner;

public class DesafioDiaSemana {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Digite o dia da semana");
		String dia = ler.nextLine();
		
		if(dia.equalsIgnoreCase("Domingo")) {
			System.out.println("1");
		}else if(dia.equalsIgnoreCase("Segunda")) {
			System.out.println("2");
		}else if(dia.replace("ç", "c").equalsIgnoreCase("Terca")) {
			System.out.println("3");
		}else if(dia.equalsIgnoreCase("Quarta")) {
			System.out.println("4");
		}else if(dia.equalsIgnoreCase("Quinta")) {
			System.out.println("5");
		}else if(dia.equalsIgnoreCase("Sexta")) {
			System.out.println("6");
		}else if(dia.replace("á", "a").equalsIgnoreCase("Sabado")) {
			System.out.println("7");
		}else {
			System.out.println("Dia inválido");
		}
	}

}
