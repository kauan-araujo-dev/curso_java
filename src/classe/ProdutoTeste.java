package classe;

import java.util.Scanner;

public class ProdutoTeste {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int a = 3;
		Produto p1 = new Produto("Notebook", 3000);
//		p1.nome = "Notebook";
//		p1.preco = 3000;
//		p1.desconto = 0.25;
		
		var p2 = new Produto();
		p2.nome = "Caneta Preta";
		p2.preco = 12.56;
		Produto.desconto = 0.90;
		
		System.out.println(p1.nome);
		System.out.println(p2.nome);
		System.out.println("Valor do produto 1: " + p1.precoComDesconto());
		System.out.println("Valor do produto 2: " + p2.precoComDesconto());
		
	}

}
