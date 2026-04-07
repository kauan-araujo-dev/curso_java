package lambdas;

import java.util.function.Predicate;

public class PredicadoComposicaoo {
	// Recebe um tipo como parametro e retorna verdadeiro e falso;
	public static void main(String[] args) {
		Predicate<Produto> isCaro = prod -> (prod.preco >= 750);
		Produto produto1 = new Produto("Notebook", 1100, 34);
		System.out.println(isCaro.test(produto1));
	}

}
