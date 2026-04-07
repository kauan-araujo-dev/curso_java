package oo.composicao;

public class CompraTeste {

	public static void main(String[] args) {
		Compra c1 = new Compra();
		c1.adicionarItem("Caneta", 20, 7.25);
		c1.adicionarItem(new Item("Borracha", 19, 2.25));
		c1.adicionarItem(new Item("Caderno", 4, 4.55));
		
		System.out.println(c1.itens.size());
		System.out.println(c1.obterValorTotal());
		
	}

}
