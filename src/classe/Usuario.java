package classe;

public class Usuario {
	String nome;
	String email;
	public boolean equals(Object objeto) {
		if(objeto instanceof Usuario) {
			Usuario outro = (Usuario) objeto;
			return outro.nome.equals(this.nome) && outro.email.equals(this.email);
		}else {
			return false;
		}
	
		
	}
}
