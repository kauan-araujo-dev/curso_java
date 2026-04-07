package fundamentos;

import java.util.Scanner;

public class DesafioCalculadora {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		double num1 = ler.nextDouble();
		double num2 = ler.nextDouble();
		String operacao = ler.next();
		double resultadoSoma = num1 + num2; 
		double resultadoSubtracao = num1 - num2; 
		double resultadoMultiplicacao = num1 * num2; 
		double resultadoDivisao = num1 / num2; 
		double resultado = 0;
		resultado = operacao.equals("+") ? resultadoSoma : resultado;
		resultado = operacao.equals("-") ? resultadoSubtracao : resultado;
		resultado = operacao.equals("*") ? resultadoMultiplicacao : resultado;
		resultado = operacao.equals("/") ? resultadoDivisao : resultado;
		
		System.out.println("O resultado da operação é: " + resultado);
		
		
		
		
		
		
	}

}
