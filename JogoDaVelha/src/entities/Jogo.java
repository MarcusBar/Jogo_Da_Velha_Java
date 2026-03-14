package entities;
import java.util.*;
public class Jogo {
	private Tabela tabela = new Tabela();
	private Jogador jogador1 = new Jogador(1);
	private Jogador jogador2 = new Jogador(-1);
	
	
	public Tabela getTabela() {
		return tabela;
	}
	public Jogador getJogador1() {
		return jogador1;
	}
	public void setJogador1(Jogador jogador1) {
		this.jogador1 = jogador1;
	}
	public Jogador getJogador2() {
		return jogador2;
	}
	public void setJogador2(Jogador jogador2) {
		this.jogador2 = jogador2;
	}
	
	public void iniciarJogo() {
		try (Scanner ss = new Scanner(System.in)) {
		
			boolean vitoria = false;
			System.out.println("Jogo iniciado");
			tabela.reiniciarTabela();
			
			while(vitoria == false) {
				tabela.imprimirTabela();
				
				boolean posicaoValida = false;
					while(posicaoValida == false) {
					System.out.println("VEZ DO JOGADOR 1");
					int[] posicao = jogador1.jogar();
					if(tabela.verificarPosicao(posicao[0], posicao[1])) {
						tabela.inserirForma(posicao, jogador1.getId());
						tabela.imprimirTabela();
						posicaoValida = true;
					}else {
						System.out.println("A Posição está ocupada, tente novamente!");
						tabela.imprimirTabela();
					}
				}
				if(tabela.vitoria(jogador1.getId()) == true ) {
					System.out.println("Jogador 1 venceu!");
					break;
				}else if (tabela.empate()) {
					System.out.println("Empate!");
					break;
				}
				
				posicaoValida = false;
				while(posicaoValida == false) {
					System.out.println("VEZ DO JOGADOR 2");
					int[] posicao = jogador2.jogar();
					if(tabela.verificarPosicao(posicao[0], posicao[1])) {
						tabela.inserirForma(posicao, jogador2.getId());
						tabela.imprimirTabela();
						posicaoValida = true;
					}else {
						System.out.println("A Posição está ocupada, tente novamente!");
						tabela.imprimirTabela();
					}
				
				}
				if(tabela.vitoria(jogador2.getId()) == true ) {
					System.out.println("Jogador 2 venceu!");
					break;
				}else if (tabela.empate()) {
					System.out.println("Empate!");
					break;
				}
			}	
		}
	}
}