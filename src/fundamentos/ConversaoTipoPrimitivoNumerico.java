 package fundamentos;

public class ConversaoTipoPrimitivoNumerico {

	public static void main(String[] args) {
		
		double a = 1; // implícita
		System.out.println(a);
		
		//Coversão explicita
		float b = (float)1.46767567567567567576756;
		System.out.println(b);
		
		int c = 4;
		byte d = (byte)c;
		
		System.out.println(d);
		
		double e = 1;
		int f = (int)e;
		System.out.println(f);
		
		
		
	}

}
