package classe;

public class Pessoa {
	String nome;
	double peso;
	
	Pessoa(String nome, double peso){
		this.nome = nome;
		this.peso = peso;
	}
	Pessoa(){
		
	}
	void comer(Comida comida){
		peso += comida.peso;
	}
}
