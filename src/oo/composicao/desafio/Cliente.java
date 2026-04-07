package oo.composicao.desafio;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Cliente {
	String nome;
	List<Compra> listaCompra = new ArrayList<Compra>();
	
	public Cliente(String nome) {
		super();
		this.nome = nome;
	}
	void adicionar(Compra compra) {
		listaCompra.add(compra);
	}
	double obterValorTotal() {
		double total = 0;
		for(Compra compra: listaCompra) {
			for(Item item : compra.listaItens) {
				total += (item.produto.preco * item.quantidade);
			}
		}
		return total;
	}
}
