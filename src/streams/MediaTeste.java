package streams;

public class MediaTeste {
	public static void main(String[] args) {
		Media m1 = new Media();
		m1.adicionar(9.6).adicionar(9.3);
		
		Media m2 = new Media();
		m2.adicionar(8.6).adicionar(6.4);
		
		System.out.println(m1.getValor());
		System.out.println(m2.getValor());
		
		System.out.println(Media.combinar(m1, m2).getValor());
		
	}
}
