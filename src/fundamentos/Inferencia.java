package fundamentos;

public class Inferencia {

	public static void main(String[] args) {
		double a = 4.5;
		System.out.println(a);
		
		//Ele vai inferior o tipo pelo valor atribuido
		var b = 4.5;
		System.out.println(b);
		
		var c = "Texto";
		c = "Outro texto";
		System.out.println(c);
		
		double d; //variável foi declarada
		d = 13.6; // variável foi inicializada
		System.out.println(d); // usada!
		
//		// Precisamos iniacializar para o java saber qual é o tipo
//		var e;
//		e = 14.5;
		
		// Não pode colocar um real em um inteiro
//		var f = 12;
//		f = 3.4;
	}

}
