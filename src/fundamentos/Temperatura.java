package fundamentos;

public class Temperatura {
	
	public static void main(String[] args) {
		double fahrenheit = 212;
		final double FATOR = 32;
		final double MULTIPLICADOR = 5.0 / 9;
		double celsius = (fahrenheit - FATOR) * MULTIPLICADOR;
		
		System.out.println("O resultado é " + celsius + "C ");
		fahrenheit = 106;
		celsius = (fahrenheit - FATOR) * MULTIPLICADOR;
		System.out.println("O resultado é " + celsius + "C ");
	}

}
