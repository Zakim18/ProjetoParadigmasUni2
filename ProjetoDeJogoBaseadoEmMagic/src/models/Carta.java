package models;

public class Carta {

    private String nome;
    private String tipo;
    private int id;
    private int up;
    private int left;
    private int down;
    private int right;
    




	public Carta (String nome, String tipo,int id, int up, int left, int down, int right){
        this.nome = nome;
        this.tipo = tipo;
        this.id = id;
        this.up = up;
        this.left = left;
        this.down = down;
        this.right = right;
    }
	
	
    public int getUp() {
		return up;
	}

    public void setUp(int up) {
        this.up = up;
    }

    public int getLeft() {
		return left;
	}

    public void setLeft(int left) {
        this.left = left;
    }

    public int getDown() {
		return down;
	}

    public void setDown(int down) {
        this.down = down;
    }

    public int getRight() {
		return right;
	}

    public void setRight(int right) {
        this.right = right;
    }

    public String getTipo() {
        return tipo;
    }

    public int getId() {
        return id;
    }

    public String retornarValor(int valor){
        if(valor == 10){
            return "A";
        }else{
           return "" + valor;
        }

    }

    public void AtivarAscension(Carta carta){
        if(this.tipo.equals(carta.getTipo())){
            if(up<10){
                setUp(getUp() + 1);
            }
            if(left<10){
                setLeft(getLeft() + 1);
            }
            if(down<10){
                setDown(getDown() + 1);
            }
            if(right<10){
                setRight(getRight() + 1);
            }
        }
    }
    
    @Override
    public String toString(){
        return nome + " (" + tipo + ")" + "- Up:" + retornarValor(up) + " | Left:" + retornarValor(left) + " | Right:" + retornarValor(right) + " | Down:" + retornarValor(down);
    }
}
