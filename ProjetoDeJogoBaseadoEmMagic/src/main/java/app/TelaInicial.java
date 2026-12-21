
package app;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

import javafx.geometry.Pos;
import javafx.stage.Stage;
import models.Carta;
import models.Jogo;

public class TelaInicial {

    public void mostrar(Stage stage) {

        // Titulo do jogo
        Label titulo = new Label("TRIPLE TRIAD");

        // Identificacao dos jogadores
        Label jogador1 = new Label("Nome do Jogador 1:");
        TextField campoJogador1 = new TextField();
        campoJogador1.setPromptText("Digite o nome do jogador 1");

        Label jogador2 = new Label("Nome do Jogador 2:");
        TextField campoJogador2 = new TextField();
        campoJogador2.setPromptText("Digite o nome do jogador 2");

        // Botao para iniciar a partida
        Button iniciar = new Button("Iniciar Partida");

        // Mensagem para apresentar erros
        Label mensagem = new Label();

        iniciar.setOnAction(event -> {

            String nome1 = campoJogador1.getText();
            String nome2 = campoJogador2.getText();

            if (nome1.trim().isEmpty() || nome2.trim().isEmpty()) {

                mensagem.setText("Preencha os nomes dos dois jogadores, com pelo menos 1 caractere válido.");

            } else {

                Jogo jogo = new Jogo();

                if (jogo.prepararJogadores(nome1, nome2)) {

                    ArrayList<Carta> cartas = jogo.getCartasParaEscolha();

                    TelaSelecao tela = new TelaSelecao();
                    tela.mostrar(stage, jogo);
                }

            }
        });

        // Organizacao dos componentes
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
                titulo,
                jogador1,
                campoJogador1,
                jogador2,
                campoJogador2,
                iniciar,
                mensagem);

        Scene cena = new Scene(layout, 600, 450);

        stage.setTitle("Triple Triad");
        stage.setScene(cena);
        stage.setResizable(false);
        stage.show();
    }
}
