package controle;

import java.util.Scanner;

public class If {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe a média: ");
		double media = ler.nextDouble();
		
		if (media <= 10 && media >= 7) {
			System.out.println("Aprovado");
		}
		
		if (media >= 4.5 && media < 7) {
			System.out.println("Recuperação");
		}
		boolean criterioReprovacaoAtinjido = media < 4.5 && media >= 0;
		if (criterioReprovacaoAtinjido) {
			System.out.println("Reprovado");
		}
		 ler.close();
	}

}
