package lambdas;

public class Threads {
	public static void main(String[] args) {
		Runnable trabalho = new Runnable() {
			public void run() {
				System.out.println("Teste");
			}
			
			

		};
		Thread t1 = new Thread(trabalho);
		
		t1.start();
	}
}
