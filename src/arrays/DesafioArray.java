package arrays;

import java.util.Scanner;

public class DesafioArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite a quantidade de alunos");
		int quantidadeAlunos = sc.nextInt();
		double notas[] = new double[quantidadeAlunos];
		for (int i = 0; i < notas.length; i++) {
			System.out.println("Digite a nota do " + (i + 1));
			notas[i] = sc.nextDouble();
		}
		double totalNotas = 0;
		for(double nota : notas) {
			totalNotas += nota;
		}
		
		System.out.println("A média é: " + (totalNotas / notas.length));
		
		sc.close();
	}
}
