package oo.heranca.teste;

import oo.heranca.desafio.Carro;
import oo.heranca.desafio.Civic;
import oo.heranca.desafio.Ferrari;

public class CarroTeste {

	public static void main(String[] args) {
		Ferrari ferrari = new Ferrari();
		Carro civic = new Civic();
		
		ferrari.ligarTurbo();
		ferrari.acelerar();
		ferrari.acelerar();
		ferrari.acelerar();
		ferrari.acelerar();
		ferrari.frear();
		System.out.println(ferrari.velocidadeDoAr());
		
		System.out.println("Ferrari: " + ferrari.velocidadeAtual);
		
		civic.acelerar();
		civic.acelerar();
		civic.acelerar();
		civic.acelerar();
		civic.frear();
		
		System.out.println("Civic: " + civic.velocidadeAtual);
	}

}
