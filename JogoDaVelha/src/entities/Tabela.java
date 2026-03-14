package entities;

public class Tabela {

	private int[][] tabela = new int[3][3];

	public Tabela() {
	}

	public int[][] getTabela() {
		return tabela;
	}

	public boolean verificarPosicao(int linha, int coluna) {
		if (tabela[linha][coluna] == 0) {
			return true;
		} else {
			return false;
		}

	}

	public void reiniciarTabela() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				tabela[i][j] = 0;
			}
		}
	}

	public void imprimirTabela() {
		System.out.println("0 1 2");
		for (int i = 0; i < 3; i++) {
			
			for (int j = 0; j < 3; j++) {

				if (tabela[i][j] == 1) {
					System.out.print("O");
				} else if (tabela[i][j] == -1) {
					System.out.print("X");
				} else {
					System.out.print(" ");
				}
				System.out.print("|");
			}
			System.out.println(" " + i);
		}
		System.out.println("\n =======================================");
	}

	public void inserirForma(int[] posicao, int idDoJogador) {
		boolean jogadaValida = false;
		while (jogadaValida == false) {
			int linha = posicao[0];
			int coluna = posicao[1];
			tabela[linha][coluna] = idDoJogador;
			jogadaValida = true;

		}
	}
	
	public boolean vitoriaHorizontal( int idJogador) {
		if (tabela[0][0] == idJogador && tabela[0][1] == idJogador && tabela[0][2] == idJogador ||
				tabela[1][0] == idJogador && tabela[1][1] == idJogador && tabela[1][2] == idJogador ||
				tabela[2][0] == idJogador && tabela[2][1] == idJogador && tabela[2][2] == idJogador ) {
			return true;
		}else {
			return false;
		}
	}
	
	public boolean vitoriaVertical(int idJogador) {
		if (tabela[0][0] == idJogador && tabela[1][0] == idJogador && tabela[2][0] == idJogador ||
				tabela[0][1] == idJogador && tabela[1][1] == idJogador && tabela[2][1] == idJogador ||
				tabela[0][2] == idJogador && tabela[1][2] == idJogador && tabela[2][2] == idJogador ) {
			return true;
		}else {
			return false;
		}
	}
	
	public boolean vitoriaDiagonal(int idJogador) {
		if (tabela[0][0] == idJogador && tabela[1][1] == idJogador && tabela[2][2] == idJogador ||
				tabela[0][2] == idJogador && tabela[1][1] == idJogador && tabela[3][0] == idJogador ) {
			return true;
		}else {
			return false;
		}
	}
	
	public boolean vitoria(int idJogador) {
		if(vitoriaHorizontal(idJogador) == true || vitoriaVertical(idJogador) == true || vitoriaDiagonal(idJogador) == true) {
			return true;
		}else{
			return false;	
		}
	}
	
	public boolean empate() {
		int contagem = 0;
		
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if(tabela[i][j] != 0) {
					contagem++;
				}
			
			}
			if(contagem == 9) {
				return true;
			}
		}
		
		return false;
	}
}