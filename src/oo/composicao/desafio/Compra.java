package oo.composicao.desafio;

import java.util.ArrayList;
import java.util.List;

public class Compra {
	List<Item> listaItens = new ArrayList<Item>();
	
	void adicionar(Item item) {	
		listaItens.add(item);
	}
}
