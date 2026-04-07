package oo.polimorfismo;

public class Jantar {
	public static void main(String[] args) {
		Arroz arroz = new Arroz(0.10);
		Sorvete sorvete = new Sorvete(0.5);
		Feijao feijao = new Feijao(0.2);
		
		Pessoa p1 = new Pessoa(100);
		
		p1.comer(arroz);
		p1.comer(arroz);
		p1.comer(feijao);
		
		System.out.println(p1.getPeso());
		
	}
}
