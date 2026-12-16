package models;

public class Posicao {

    private Carta carta;
    private Jogador proprietario;

    public Posicao() {
        this.carta = null;
        this.proprietario = null;
    }

    public void put(Carta carta, Jogador proprietario) {
        this.carta = carta;
        this.proprietario = proprietario;
    }

    public Carta getCarta() {
        return carta;
    }

    public Jogador getProprietario() {
        return proprietario;
    }

    public boolean isnull() {
        return carta == null;
    }

    public void mudarProprietario(Jogador novoProprietario) {        this.proprietario = novoProprietario;
    }

    public int value(String direcao) {
        switch (direcao) {
            case "UP":
                return carta.getUp();

            case "DOWN":
                return carta.getDown();

            case "LEFT":
                return carta.getLeft();

            case "RIGHT":
                return carta.getRight();

            default:
                throw new IllegalArgumentException(
                    "Direção inválida: " + direcao
                );
        }
    }
    public String showCardField() {
    	String nome;
    	if (proprietario!= null) {
    		nome= proprietario.getNome();
    	}else {
    		nome = "";
    	}
    	
    	String info;
    	if(this.carta != null) {
    		info = "/" + carta.getTipo() + " UP:"+ carta.retornarValor(carta.getUp())+ " LF:" + carta.retornarValor(carta.getLeft())
    			+ " RG:"+ carta.retornarValor(carta.getRight()) + " DN:" + carta.retornarValor(carta.getDown());
    	}else {
    		info = "";
    	}
    	String result = "[ "+ nome + info + " ]";
    	return result;
    }
    
    
    
    
}