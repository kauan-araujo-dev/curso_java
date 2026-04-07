package streams;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;

public class ImprimindoObjetos {

	public static void main(String[] args) {
		List<String> aprovados = Arrays.asList("Gui", "Lu", "Ana");
		
		for(String nome: aprovados) {
			System.out.println(nome);
		}
		System.out.println();
		Iterator<String> it = aprovados.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println();
		Stream<String> st = aprovados.stream();
		
		st.forEach(System.out::println);
	}

}
