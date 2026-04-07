package colecoes;

import java.util.HashSet;

public class Hash {

	public static void main(String[] args) {
		HashSet<Usuario> usuarios = new HashSet<>();
		
		usuarios.add(new Usuario("Carlos"));
		usuarios.add(new Usuario("Lia"));
		usuarios.add(new Usuario("Manu"));
		usuarios.add(new Usuario("Jadson"));
		
		boolean resultado = usuarios.contains(new Usuario("Guilherme"));
		
		System.out.println(resultado);
	}

}
