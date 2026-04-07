package oo.composicao.desafio;

public class ClienteTeste {
	public static void main(String[] args) {
		Cliente cliente1 = new Cliente("Pedro");
		Compra compra1 = new Compra();
		Compra compra2 = new Compra();
		Item item1 = new Item(10, new Produto("Caneta", 10.99));
		Item item2 = new Item(13, new Produto("Borracha", 13.99));
		Item item3 = new Item(8, new Produto("Tesoura", 15.44));
		Item item4 = new Item(4, new Produto("Gilette", 9.83));
		
		compra1.adicionar(item1);
		compra1.adicionar(item4);
		
		compra2.adicionar(item2);
		compra2.adicionar(item3);
		cliente1.listaCompra.add(compra1);
		Cliente cliente2 = new Cliente("Maria");
		cliente2.listaCompra.add(compra2);
		
		System.out.println("Cliente 1: " + cliente1.obterValorTotal());
		System.out.println("Cliente 2: " + cliente2.obterValorTotal());
	}
}
