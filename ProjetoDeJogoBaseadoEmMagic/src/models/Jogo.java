package models;

import java.util.*;

import static java.lang.Math.random;

import java.lang.ref.Cleaner;
import java.lang.ref.Cleaner.Cleanable;

public class Jogo {
	private Scanner teclado = new Scanner(System.in);
	
	private Tabuleiro sistema;
	private Jogador playerOne;
	private Jogador playerTwo;
	private Jogador currentPlayer;
	
	
	public Jogo() {
		sistema = new Tabuleiro();
	}

	public void inicio () throws Exception {
		boolean parada = sistema.isfull();
		System.out.println("====== Game ======");

		String nome1 = lerString("Insira o nome do Jogador 1: ");
		String nome2 = lerString("\nInsira o nome do Jogador 2: ");
		clearVision();
		
		startPlayers(nome1, nome2);

		do{
			System.out.println("========= Turno do jogador " + currentPlayer.getNome() + " =========");
			
			System.out.println(currentPlayer.getNome() + ":\n");
			System.out.println(currentPlayer.showCards());
			
			System.out.println(sistema.toViewField());
			
			if (currentPlayer == playerOne) {
				System.out.println(playerTwo.getNome() + ":\n");
				System.out.println(playerTwo.showCards());
			}else {
				System.out.println(playerOne.getNome() + ":\n");
				System.out.println(playerOne.showCards());
			}
			
			Carta turnCards = choiceCard(currentPlayer);
			int pronto = 1;
			do {
				if ( turnCards != null) {
					int linha = lerNum("\nEm qual linha deseja colocar-la:");
					int coluna = lerNum("\nEm qual coluna deseja coloca-la:");
					
					if (sistema.putCard(linha-1, coluna-1, turnCards, currentPlayer)) {
						teclado.nextLine();
						System.out.println("turno finalizado aperte enter para continuar...");
						teclado.nextLine();
						pronto = 0;
					}else {
						System.out.println("posição da carta inválida");
						System.out.println("\ndigite uma posição valida para continuar");
				}
			}
			}while (pronto != 0);
				if (currentPlayer == playerOne) {
					currentPlayer = playerTwo;
				}else {
					currentPlayer = playerOne;
				}
				
				clearVision();
				parada = sistema.isfull();
		} while (parada == false);
		
		finalizar();
	}
	private void finalizar() {

	    System.out.println(sistema.toViewField());

	    System.out.println("\n=== FIM DE JOGO ===");

	    System.out.println(playerOne.getNome()
	            + " - Pontuação: " + playerOne.getPontuacao());

	    System.out.println(playerTwo.getNome()
	            + " - Pontuação: " + playerTwo.getPontuacao());

	    if (playerOne.getPontuacao() > playerTwo.getPontuacao()) {
	        System.out.println("Vencedor: " + playerOne.getNome());

	    } else if (playerTwo.getPontuacao() > playerOne.getPontuacao()) {
	        System.out.println("Vencedor: " + playerTwo.getNome());

	    } else {
	    	System.out.println("Vencedor: " + sistema.Desempate(playerOne, playerTwo).getNome());
	    }
	}

	
	
	private Carta choiceCard(Jogador player) throws Exception {
		int escolha = lerNum("Escolha uma carta para jogar:");
		
		try {
			Carta cartaEscolhida = player.getCartas().get(escolha-1);
				if (cartaEscolhida != null) {
				player.removeCard(cartaEscolhida);
				return cartaEscolhida;
			}else {
				return choiceCard(player);
		}
		}catch (Exception e) {
			System.out.println("numero invalido, digite outro");
			return choiceCard(player);
			}
	}
	
	private boolean startPlayers (String nome, String nome2) {
    	if ( nome.isBlank() || nome2.isBlank() ) {
    		return false;
    	}

		Map<Integer, Carta> cartas = new HashMap<>();

		cartas.put(1, new Carta("Gayla", "THUNDER", 1 , 2, 4, 4, 1));
		cartas.put(2,new Carta("Mesmerize", "NEUTRAL", 2,  5, 4, 3, 3));
		cartas.put(3,new Carta("Forbidden", "NEUTRAL", 3, 6, 2, 3, 6));
		cartas.put(4,new Carta("Cactuar", "NEUTRAL", 4, 6, 3, 6, 2));
		cartas.put(5, new Carta("Bomb", "FIRE", 5, 2, 3, 6, 7));
		cartas.put(6, new Carta("Blue Dragon", "POISON", 6, 6, 3, 7, 2));
		cartas.put(7, new Carta("PuPu", "NEUTRAL", 7, 3, 1, 2, 10));
		cartas.put(8, new Carta("Wedge, Biggs", "NEUTRAL", 8, 6, 7, 2, 6));
		cartas.put(9, new Carta("Iguion", "NEUTRAL", 9, 8, 2, 8, 2));
		cartas.put(10, new Carta("Propagator", "NEUTRAL", 10, 8, 8, 4, 4));
		cartas.put(11, new Carta("Tiamat", "NEUTRAL", 11, 8, 4, 5, 8));
		cartas.put(12, new Carta("Chubby Chocobo", "NEUTRAL", 12, 4, 9, 8, 4));
		cartas.put(13, new Carta("Shiva", "ICE", 13, 6, 9, 4, 7));
		cartas.put(14, new Carta("Minotaur", "EARTH", 14, 9, 9, 2, 5));
		cartas.put(15, new Carta("Leviathan", "WATER", 15, 7, 7, 1, 10));
		cartas.put(16, new Carta("Alexander", "HOLY", 16, 9, 2, 4, 10));
		cartas.put(17, new Carta("Eden", "NEUTRAL", 17, 4, 10, 9, 4));
		cartas.put(18, new Carta("Selphie", "NEUTRAL", 18, 10, 4, 6, 8));
		cartas.put(19, new Carta("Rinoa", "NEUTRAL", 19, 4, 10, 2, 10));
		cartas.put(20, new Carta("Squall", "NEUTRAL", 20, 10, 9, 6, 4));


    	this.playerOne = new Jogador(nome);
    	this.playerTwo = new Jogador(nome2);
    	
    	Map CartasPlayer2 = escolherCartas(cartas, playerOne);
		escolherCartas(CartasPlayer2, playerTwo);

		trocasCartasEntreJogadores(playerOne, playerTwo);
		trocasCartasEntreJogadores(playerTwo, playerOne);

    	this.currentPlayer = playerOne;
    	return true;
    }
	
	
	private int lerNum(String texto) {
		System.out.print(texto);
		int num = teclado.nextInt();
		return num;
	}
	
	private String lerString (String texto) {
		System.out.print(texto);
		String tx= teclado.nextLine();
		return tx;
	}

	private Map escolherCartas(Map<Integer, Carta> cartas, Jogador player) throws IllegalArgumentException {
		Map<Integer, Carta> novoMap = cartas;
		Map<Integer, Carta> aux = new HashMap();
		Random gerador = new Random();
		int ids = 0;

		for(int i = 0; i < 10; i++){
			int cartaAleatoria = gerador.nextInt(1, 20);
			while(aux.containsValue(novoMap.get(cartaAleatoria))){
				cartaAleatoria = gerador.nextInt(1, 20);
			}
			aux.put(ids, novoMap.get(cartaAleatoria));
			ids++;
		}

		System.out.println("Jogador " + player.getNome() + " Escolha suas 5 cartas");
		for(int i = 0; i < 5; i++){
			System.out.println("\nCartas Disponíveis\n");
			System.out.println("\t" + aux.size());
			for(int j = 0; j < 10; j++){
				if(aux.get(j)!= null){
					System.out.println((j+1) + " " +  aux.get(j));
				}
			}
			System.out.println("\nCartas Selecionadas\n");
			System.out.println(player.showCards());

			int comparador = player.getCartas().size();
			while(player.getCartas().size() == comparador){
				int cartaSelecionada = lerNum("\nSelecione o número da carta: ");
				try {
					selecao(cartaSelecionada, player, novoMap, aux);
				} catch (IllegalArgumentException e){
					System.out.println("Digite um número válido");
				}
			}
		}
		return novoMap;
	}

	private void trocasCartasEntreJogadores(Jogador atual, Jogador oponente){
		System.out.println("Jogador: " + atual.getNome());
		System.out.println("\nSuas cartas");
		System.out.println("\n" + atual.showCards());
		System.out.println("\nCartas do oponente");
		System.out.println("\n" + oponente.showCards());

		int idEnviada = lerNum("\nDigite o número da carta que deseja trocar: ");
		int idRecebida = lerNum("Digite a carta que deseja pegar: ");
		Carta enviada = atual.getCartas().get(idEnviada-1);
		Carta recebida = oponente.getCartas().get(idRecebida-1);

		Carta aux = enviada;
		atual.getCartas().set(idEnviada-1, recebida);
		oponente.getCartas().set(idRecebida-1, aux);
		clearVision();
	}
	
	private void clearVision() {
		for (int i=0;i<20;i++) {
			System.out.println("");
		}
	}
	
	public void selecao(int cartaDesejada, Jogador player, Map<Integer, Carta> novoMap, Map<Integer, Carta> aux){
		if(cartaDesejada < 0 || cartaDesejada > 10 || aux.get(cartaDesejada-1) == null){
			throw new IllegalArgumentException();
		}
		player.addCard(aux.get(cartaDesejada-1));
		novoMap.remove(aux.get(cartaDesejada-1).getId());
		aux.remove(cartaDesejada-1);
		clearVision();
	}

}
