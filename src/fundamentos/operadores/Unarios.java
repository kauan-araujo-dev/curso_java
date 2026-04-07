package fundamentos.operadores;

public class Unarios {

	public static void main(String[] args) {
		int a = 1;
		
		int b = 2;
		
		//Pós fixada
		a++;
		a--;
		
		//Pré fixada
		++b;
		--b;
		System.out.println(a);
		System.out.println(b);
		
		System.out.println(++a == b--);
		//A precedência do pre incremento é maior
	}

}
