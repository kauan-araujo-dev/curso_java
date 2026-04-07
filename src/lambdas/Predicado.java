package lambdas;

import java.util.function.Predicate;

public class Predicado {
	// Recebe um tipo como parametro e retorna verdadeiro e falso;
	public static void main(String[] args) {
		Predicate<Integer> isPar = num -> num %2 == 0;
		Predicate<Integer> isTresDigitos = num -> num > 100 && num <= 999;
		
		System.out.println(isPar.and(isTresDigitos).test(110));
	}

}
