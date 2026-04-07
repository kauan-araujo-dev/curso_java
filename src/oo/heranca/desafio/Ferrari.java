package oo.heranca.desafio;

public class Ferrari extends Carro implements Esportivo, Luxo {
	private boolean ligarTurbo;
	private boolean ligarAr;
	public Ferrari() {
		super(315);
		setDelta(15);;
	}
	public void ligarAr() {
		ligarAr = true;
	}
	public void desligarAr() {
		ligarAr = false;
	}
	@Override
	public void ligarTurbo() {
		ligarTurbo = true;
	}
	@Override
	public void desligarTurbo() {
		ligarTurbo = false;
	}
	public int getDelta() {
		if(ligarTurbo && !ligarAr) {
			return 35;
		}if(!ligarTurbo && !ligarAr) {
			return 20;
		}else {
			return 15;
		}
	}
}
