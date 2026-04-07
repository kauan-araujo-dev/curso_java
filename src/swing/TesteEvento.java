package swing;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TesteEvento implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		System.out.println("Classe externa");
	}

}
