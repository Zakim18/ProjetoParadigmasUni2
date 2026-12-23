package app;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import models.Jogo;

public class TelaInicial {

    public void mostrar(Stage stage) {

        // Titulo do jogo
        Label titulo = new Label("TRIPLE TRIAD");
        titulo.setStyle(
                "-fx-font-size: 42px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #E7C987;" +
                        "-fx-font-family: Georgia;");

        Label subtitulo = new Label("CARD BATTLE");
        subtitulo.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-text-fill: #AEBACB;" +
                        "-fx-letter-spacing: 4px;");

        // Identificacao dos jogadores
        Label jogador1 = new Label("JOGADOR 1");
        jogador1.setStyle(
                "-fx-text-fill: #75B9FF;" +
                        "-fx-font-size: 17px;" +
                        "-fx-font-weight: bold;");

        TextField campoJogador1 = new TextField();
        campoJogador1.setPromptText("Digite seu nome");
        campoJogador1.setStyle(
                "-fx-background-color: #101827;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: #8290A3;" +
                        "-fx-border-color: #75B9FF;" +
                        "-fx-border-radius: 6px;" +
                        "-fx-background-radius: 6px;" +
                        "-fx-padding: 10px;");

        Label jogador2 = new Label("JOGADOR 2");
        jogador2.setStyle(
                "-fx-text-fill: #FF8585;" +
                        "-fx-font-size: 17px;" +
                        "-fx-font-weight: bold;");

        TextField campoJogador2 = new TextField();
        campoJogador2.setPromptText("Digite seu nome");
        campoJogador2.setStyle(
                "-fx-background-color: #101827;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: #8290A3;" +
                        "-fx-border-color: #FF8585;" +
                        "-fx-border-radius: 6px;" +
                        "-fx-background-radius: 6px;" +
                        "-fx-padding: 10px;");

        // Painel do jogador 1
        VBox painelJogador1 = new VBox(12);
        painelJogador1.setAlignment(Pos.CENTER);
        painelJogador1.setPadding(new Insets(20));
        painelJogador1.setStyle(
                "-fx-background-color: #1C2B40;" +
                        "-fx-background-radius: 12px;");

        painelJogador1.getChildren().addAll(
                jogador1,
                campoJogador1);

        // Painel do jogador 2
        VBox painelJogador2 = new VBox(12);
        painelJogador2.setAlignment(Pos.CENTER);
        painelJogador2.setPadding(new Insets(20));
        painelJogador2.setStyle(
                "-fx-background-color: #39212B;" +
                        "-fx-background-radius: 12px;");

        painelJogador2.getChildren().addAll(
                jogador2,
                campoJogador2);

        // Organizacao dos paineis
        HBox jogadores = new HBox(20);
        jogadores.setAlignment(Pos.CENTER);
        jogadores.getChildren().addAll(
                painelJogador1,
                painelJogador2);

        // Botao para iniciar a partida
        Button iniciar = new Button("INICIAR PARTIDA");

        iniciar.setStyle(
                "-fx-background-color: #806638;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-padding: 14px 35px;" +
                        "-fx-cursor: hand;");

        iniciar.setOnMouseEntered(event -> iniciar.setStyle(
                "-fx-background-color: #A88B50;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-padding: 14px 35px;" +
                        "-fx-cursor: hand;"));

        iniciar.setOnMouseExited(event -> iniciar.setStyle(
                "-fx-background-color: #806638;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8px;" +
                        "-fx-padding: 14px 35px;" +
                        "-fx-cursor: hand;"));

        // Mensagem para apresentar erros
        Label mensagem = new Label();
        mensagem.setStyle(
                "-fx-text-fill: #FF7777;" +
                        "-fx-font-size: 13px;");

        // Evento de inicializacao da partida
        iniciar.setOnAction(event -> {

            String nome1 = campoJogador1.getText();
            String nome2 = campoJogador2.getText();

            if (nome1.trim().isEmpty() || nome2.trim().isEmpty()) {

                mensagem.setText(
                        "Preencha os nomes dos dois jogadores.");

            } else {

                Jogo jogo = new Jogo();

                if (jogo.prepararJogadores(nome1, nome2)) {

                    TelaSelecao tela = new TelaSelecao();
                    tela.mostrar(stage, jogo);

                }
            }
        });

        // Texto inferior
        Label rodape = new Label(
                "Escolha seus jogadores e comece o duelo.");

        rodape.setStyle(
                "-fx-text-fill: #AEBACB;" +
                        "-fx-font-size: 12px;");

        // Organizacao geral da tela
        VBox layout = new VBox(25);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(35));

        layout.setStyle(
                "-fx-background-color: #101827;");

        layout.getChildren().addAll(
                titulo,
                subtitulo,
                jogadores,
                iniciar,
                mensagem,
                rodape);

        Scene cena = new Scene(layout, 800, 550);

        stage.setTitle("Triple Triad");
        stage.setScene(cena);
        stage.setResizable(false);
        stage.show();
    }
}
