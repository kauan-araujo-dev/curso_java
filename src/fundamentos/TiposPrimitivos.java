package fundamentos;

public class TiposPrimitivos {

	public static void main(String[] args) {
		
		//Informações do funcionários
		
		
		//Números inteiros
		byte anosDeEmpresa= 23;
		short numeroDeVoos = 542;
		int id = 56789;
		long pontosAcumulados = 3_234_845_223L;
		
		//Se colocarmos um literal que é maior que é int, devemos dizer que o literal é long
		
		// Tipos númericos reais
		//O double que é o padrão é maior que o float, então também precisamos dizer que o literal é float 
		float salario = 11_445.44F;
		
		double vendasAcumuladas = 2_991_797_103.01;
		
		//Tipo booleano
		boolean estaDeFerias = false; //true
				
		//Tipo caractere
		//Só pode uma única letra
		char status = 'A'; //Pode tabela unicode tbm;
		
		
		//Dias de empresa
		System.out.println(anosDeEmpresa * 365);
		
		//Número de viagens
		System.out.println(numeroDeVoos / 2);
		
		//Pontos por real
		System.out.println(pontosAcumulados / vendasAcumuladas);
		
		//Id e salário
		System.out.println("id " + id + "ganha: " + salario);
		
		//Férias
		System.out.println("Férias? " + estaDeFerias);
		
		//Status  
		System.out.println("Status: " + status);
		
		
		
	}

}
