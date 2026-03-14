package entities;
import java.util.*;

public class Jogador {
	
	public Scanner ss = new Scanner(System.in);
	private int id;
	
	public Jogador(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public int[] jogar() {
	
			boolean valoresCorretos = false;
			
			while(valoresCorretos == false) {
				System.out.println("Digite a Linha:");
				int l = ss.nextInt();
				System.out.println("Digite a Coluna:");
				int c = ss.nextInt();
				
				if (l > 2 || l < 0 || c > 2 || c < 0 ) {
					System.out.println("Valor incorreto! Tente novamente");
				}else {
					int[] vetor = {l, c};
					valoresCorretos = true;
					return vetor;
				}
			}
		
		return null;
	}	
}