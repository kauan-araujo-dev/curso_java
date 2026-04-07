package fundamentos;

public class AreaCircunferencia {
	public static void main(String[] args) {
		/*
		 * Alocamos um espaço da memórias, damos um nome para ele
		 * e sempre que quisermos usa-lo é só referência-lo para acessar o valor */
		double raio = 3.4;
		final double PI = 3.14159;
		double area = PI * raio * raio;
		System.out.println(area);
		raio = 10;
		
		area = PI * raio * raio;
		System.out.println("Área = " + area);
	}
}
