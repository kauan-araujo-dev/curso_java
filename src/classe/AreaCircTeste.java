package classe;

public class AreaCircTeste {

	public static void main(String[] args) {
		AreaCirc area1 = new AreaCirc(10);
		AreaCirc area2 = new AreaCirc(20);
		
		
		System.out.println("A área 1 é: " + area1.area());
		System.out.println("A área 2 é: " + area2.area());
		System.out.println("A área 3 é: " + AreaCirc.area(3));
		System.out.println("O valor de PI: " + AreaCirc.PI);
		
	}

}
