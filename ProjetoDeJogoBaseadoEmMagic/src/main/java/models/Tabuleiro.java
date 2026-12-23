package models;

public class Tabuleiro {

    private Posicao[][] cardsField;
    
    public Tabuleiro() {
    	
    	cardsField = new Posicao[3][3];
    	
		for (int i=0; i<3; i++) {
			for (int j=0; j<3; j++) {
				cardsField[i][j] = new Posicao();
			}
		}
	}
    
    public Boolean putCard (int linha, int coluna, Carta carta, Jogador player) {
    	if (linha < 0 || linha >= 3 ||
	        coluna < 0 || coluna >= 3) {
    		
    		return false;
    	}
    	if (!cardsField[linha][coluna].isnull()) {
    		return false;
    	}
    	cardsField[linha][coluna].put(carta, player);
    	capturecard(linha, coluna, player);

		for(int i=0; i < 3; i++) {
			for(int j = 0; j< 3; j++){
				if(cardsField[i][j].getCarta() != null && cardsField[i][j].getCarta() != carta){
				cardsField[i][j].getCarta().AtivarAscension(carta);
				}
			}
		}

    	return true;
    }

    public void capturecard(int linha, int coluna, Jogador player) {
    	
    	if (linha > 0) {
    		trycapture(cardsField[linha][coluna], cardsField[linha-1][coluna], 
    				   "UP", "DOWN", player);
    	}
    	if (linha <2) {
    		trycapture(cardsField[linha][coluna], cardsField[linha+1][coluna],
    				"DOWN", "UP", player);
    	}
    	
    	
    	
    	if (coluna > 0) {
    		trycapture(cardsField[linha][coluna], cardsField[linha][coluna-1], 
    				   "LEFT", "RIGHT", player);
    	}
    	
    	if (coluna < 2) {
    		trycapture(cardsField[linha][coluna], cardsField[linha][coluna+1], 
    				   "RIGHT", "LEFT", player);
    	}
    	
    }
    
   private void trycapture(Posicao currentCard, Posicao nextToCard,String AtackCard , String defenseCard , Jogador currentPlayer) {

	   if (nextToCard.isnull()) {
		   return;
	   }
	   if (nextToCard.getProprietario() == currentPlayer ) {
		   return;
	   }
	   
	   int atackValue = currentCard.value(AtackCard);
	   int defenseValue = nextToCard.value(defenseCard);
	   
	   if (atackValue > defenseValue) {
		   
		   nextToCard.getProprietario().losePoint();
		   currentPlayer.scorePoint();
		   
		   nextToCard.mudarProprietario(currentPlayer);
	   }
	   
   }
   
   public boolean isfull() {
	   for (int i=0; i<3; i++) {
		   for(int j=0; j<3; j++) {
			   if (cardsField[i][j].getCarta() == null) {
				   return false;
			   }
		   }
	   }
	   return true;
   }
   
   public String toViewField () {
	   String result = "";
	   for (int i=0; i<3; i++) {
			   for (int j=0; j<3;j++) {
				   result += "\t" + cardsField[i][j].showCardField();
			   } 
			   result += "\n";
	   }
	   return result;
   }
   public Jogador Desempate(Jogador player1, Jogador player2 ) {
		int pointP1 = 0;
		int pointP2 = 0;
		
	   for (int i=0; i<3; i++) {
		   for(int j=0; j<3; j++) {
			   if (cardsField[i][j].getProprietario() == player1) {
				   pointP1 +=1;
			   }else {
				   pointP2 +=1;
			   }
		   }
	   }
	   if (pointP1 > pointP2) {
		   return player1;
	   }else {
		   return player2;
	   }
	}

	public Posicao getPosicao(int linha, int coluna) {

		if (linha < 0 || linha >= 3 ||
				coluna < 0 || coluna >= 3) {
			return null;
		}

		return cardsField[linha][coluna];
	}


}
