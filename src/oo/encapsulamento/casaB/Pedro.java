package oo.encapsulamento.casaB;

import oo.encapsulamento.casaA.Ana;

public class Pedro extends Ana{
	Ana mae = new Ana();
	void testeAcessos() {
//		System.out.println(mae.facoDetroDeCasa);
		System.out.println(formaDeFalar);
		System.out.println(mae.todosSabem);
	}
}
