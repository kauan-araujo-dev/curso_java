package oo.heranca.teste;

import oo.heranca.Heroi;
import oo.heranca.Monstro;

public class Jogo {

	public static void main(String[] args) {
		Monstro monstro = new Monstro();
		Heroi heroi = new Heroi();
		
		monstro.x = 10;
		monstro.y = 10;
		
		heroi.x = 11;
		heroi.y = 10;
		
		System.out.println(monstro.vida);
		System.out.println(heroi.vida);
		
		monstro.atacar(heroi);
		heroi.atacar(monstro);
		
		System.out.println("Monstro - Vida: " + monstro.vida);
		System.out.println("Heroi - Vida: " + heroi.vida);
		
		monstro.atacar(heroi);
		heroi.atacar(monstro);
		
		System.out.println("Monstro - Vida: " + monstro.vida);
		System.out.println("Heroi - Vida: " + heroi.vida);
		
		
	}

}
