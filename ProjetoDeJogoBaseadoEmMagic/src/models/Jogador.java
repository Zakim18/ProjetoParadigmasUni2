package models;
import java.util.ArrayList;

public class Jogador {

    private String nome;
    private int pontuacao;
    private ArrayList<Carta> cartas;

    public Jogador(String nome) {
        this.nome = nome;
        this.pontuacao = 5;
        this.cartas = new ArrayList<>();
    }
    
    public String getNome() {
        return nome;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public ArrayList<Carta> getCartas() {
        return cartas;
    }

    public void addCard(Carta carta) {
        cartas.add(carta);
    }

    public void removeCard(Carta carta) {
        cartas.remove(carta);
    }
    
    public void scorePoint() {
    	pontuacao++;
    }
    
    public void losePoint() {
    	pontuacao--;
    }
    
    public String showCards () {
    	String results = "";
    	for (int i=0; i<cartas.size(); i++) {
    		results += "\n" + (i+1) + " - " + cartas.get(i).toString();
    	}
    	return results;
    }

}
