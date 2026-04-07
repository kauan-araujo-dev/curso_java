package lambdas;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Consumidor {

	public static void main(String[] args) {
		Consumer<Produto> imprimir = p -> System.out.println(p.nome);
		Produto produto1 = new Produto("Caneta", 11, 34);
		Produto produto2 = new Produto("Notebook", 1100, 34);
		Produto produto3 = new Produto("Lapis", 2, 34);
		imprimir.accept(produto1);
		
		List<Produto> produtos = Arrays.asList(produto1, produto2, produto3);
		
		produtos.forEach(imprimir);
		
		 
	}

}
