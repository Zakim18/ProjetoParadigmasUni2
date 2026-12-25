
package app;

import javafx.scene.layout.*;
import models.Carta;
import models.Jogo;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.stage.Stage;

public class TelaSelecao {

    private Stage stage;
    private Jogo jogo;
    private String corCarta;

    private Label jogador;
    private GridPane grade;

    public void mostrar(Stage stage, Jogo jogo) {

        this.stage = stage;
        this.jogo = jogo;
        this.corCarta = "#263449";

        Label titulo = new Label("SELEÇÃO DE CARTAS");

        titulo.setStyle(
                "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #E7C987;" +
                        "-fx-font-family: Georgia;");

        jogador = new Label();

        jogador.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #AEBACB;" +
                        "-fx-letter-spacing: 4px;");

        grade = new GridPane();

        grade.setAlignment(Pos.CENTER);
        grade.setHgap(10);
        grade.setVgap(10);

        VBox layout = new VBox(20);

        layout.setAlignment(Pos.CENTER);

        layout.setBackground(
                new Background(
                        new BackgroundFill(
                                gradiente,
                                CornerRadii.EMPTY,
                                Insets.EMPTY)));

        layout.getChildren().addAll(
                titulo,
                jogador,
                grade);

        Scene cena = new Scene(layout, 750, 500);

        stage.setTitle("Triple Triad - Seleção");
        stage.setScene(cena);

        atualizarTela();
    }

    private void atualizarTela() {

        if (jogo.getCurrentPlayer() == jogo.getPlayerOne()) {

            corCarta = "#263449";
        } else {
            corCarta = "#632B35";
        }

        jogador.setText(
                "Vez de: " + jogo.getCurrentPlayer().getNome()
                        + " | Cartas selecionadas: "
                        + jogo.getCurrentPlayer().getCartas().size()
                        + "/5");
        grade.getChildren().clear();

        if (jogo.selecaoFinalizada()) {

            jogador.setText("Seleção concluída!");

            Label mensagem = new Label(
                    "Os dois jogadores escolheram suas cinco cartas.");

            grade.add(mensagem, 0, 0);

            TelaJogo tela = new TelaJogo();
            tela.mostrar(stage, jogo);

            return;
        }

        for (int i = 0; i < jogo.getCartasParaEscolha().size(); i++) {

            Carta carta = jogo.getCartasParaEscolha().get(i);

            StackPane cartaVisual = aparenciaCarta(carta);

            int coluna = i % 5;
            int linha = i / 5;

            grade.add(cartaVisual, coluna, linha);
        }
    }

    private StackPane aparenciaCarta(Carta carta) {

        Label nome = new Label(carta.getNome());
        Label tipo = new Label(carta.getTipo());

        Label cima = new Label(carta.retornarValor(carta.getUp()));
        Label esquerda = new Label(carta.retornarValor(carta.getLeft()));
        Label direita = new Label(carta.retornarValor(carta.getRight()));
        Label baixo = new Label(carta.retornarValor(carta.getDown()));

        VBox nomeETipo = new VBox(2, nome, tipo);
        nomeETipo.setAlignment(Pos.CENTER);
        nomeETipo.setMaxSize(VBox.USE_PREF_SIZE, VBox.USE_PREF_SIZE);
        nomeETipo.setTranslateY(38);
        nomeETipo.setStyle(
                "-fx-background-color: #00000066;"
        );

        StackPane cartaVisual = new StackPane(nomeETipo, cima, esquerda, direita, baixo);
        cartaVisual.setMinSize(120, 160);
        cartaVisual.setPrefSize(120, 160);
        cartaVisual.setMaxSize(120, 160);

        // valores nas extremidades
        StackPane.setAlignment(cima, Pos.TOP_CENTER);
        StackPane.setAlignment(esquerda, Pos.CENTER_LEFT);
        StackPane.setAlignment(direita, Pos.CENTER_RIGHT);
        StackPane.setAlignment(baixo, Pos.BOTTOM_CENTER);

        // distância das bordas
        for (Label l : new Label[] { cima, esquerda, direita, baixo }) {
            StackPane.setMargin(l, new Insets(2));
        }


        String imagem = "/imagens/cartasSelecao/" + carta.getId() + ".png";
        cartaVisual.setStyle(
                        "-fx-background-image: url('" + imagem + "');" +
                        "-fx-background-size: cover;" +
                        "-fx-background-position: center;" +
                        "-fx-background-repeat: no-repeat;" +
                        "-fx-border-color: #F5D58A;" +
                        "-fx-border-width: 3;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 7;" +
                        "-fx-cursor: hand;");

        nome.setStyle("-fx-text-fill: #F5D58A; -fx-font-weight: bold;");
        tipo.setStyle("-fx-text-fill: #F5D58A; -fx-font-size: 10px;");

        for (Label l : new Label[] { cima, esquerda, direita, baixo }) {
            l.setStyle(
                    "-fx-background-color: #1C2B40;" +
                            "-fx-text-fill: #F5D58A;" +
                            "-fx-font-weight: extra-bold;" +
                            "-fx-border-width: 2px;" +
                            "-fx-border-color: #F5D58A;" +
                            "-fx-border-radius: 3;");
        }
            // EVENTO DE CLIQUE NA CARTA
        cartaVisual.setOnMouseClicked(event -> {

            boolean selecionou = jogo.selecionarCarta(carta);

            if (selecionou) {

                atualizarTela();

            }
        });

        return cartaVisual;
    }

    LinearGradient gradiente = new LinearGradient(
            0, 0, 1, 1,
            true,
            CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#101827")),
            new Stop(1, Color.web("#2e1117")));

}