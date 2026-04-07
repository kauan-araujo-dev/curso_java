package fundamentos;

public class Wrappers {

	public static void main(String[] args) {
		// byte
		Byte b = 100;
		Short s = 1000;
		Integer i = 10000;
		/*O long é o único que precisa de sufixo, por que ele é maior que int, 
		então precisa entar explícito que irá lidar com números maiores que o 
		padrão,coisa que não acontece com byte e short */
		Long l = 100000L;
		
		Float f = 123.10f;
		System.out.println(f);
		
		Double d = 2454.5;
		System.out.println(d);
		
		System.out.println(b.byteValue());
		System.out.println(s.toString());
		System.out.println(i * 3);
		System.out.println(l / 3);
		
		//Boolean
		Boolean bo = Boolean.parseBoolean("true");
		System.out.println(bo);
		System.out.println(bo.toString().toUpperCase());
		
		//Character
		Character c = '#';
		System.out.println(c + "...");
		
	}

}
