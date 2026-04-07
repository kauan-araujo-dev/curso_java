package classe;

public class DataTeste {

	public static void main(String[] args) {
		Data data = new Data();
		data.dia = 04;
		data.mes = 01;
		data.ano = 2007;
		
		System.out.println(data.obterDataFormatada());
		Data data1 = new Data(13, 02, 2007);

		
		System.out.println(data1.obterDataFormatada());
		
	}

}
