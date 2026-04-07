package colecoes;

import java.util.ArrayList;

public class Lista {

	public static void main(String[] args) {
		ArrayList<Usuario> lista = new ArrayList<>();
		
		lista.add(new Usuario("Carlos"));
		lista.add(new Usuario("Lia"));
		lista.add(new Usuario("Manu"));
		lista.add(new Usuario("Jadson"));
		
		System.out.println(lista.get(2));
		System.out.println("Removido: "+ lista.remove(new Usuario("Manu")));
		System.out.println("Tem: "+ lista.contains(new Usuario("Lia")));
		
		for(Usuario u: lista) {
			System.out.println(u.nome);
		}
	}

}
