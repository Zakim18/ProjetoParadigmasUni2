package app;

import models.Carta;
import models.Jogo;
import models.Jogador;
import models.Posicao;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.stage.Stage;

public class TelaJogo {

        private Stage stage;
        private Jogo jogo;

        private Label turno;
        private Label placar;
        private Label instrucao;

        private GridPane tabuleiro;

        private VBox maoPlayerOne;
        private VBox maoPlayerTwo;

        private Carta cartaSelecionada;

        private final String AZUL = "#263449";
        private final String VERMELHO = "#632B35";
        private final String DOURADO = "#F5D58A";

        public void mostrar(Stage stage, Jogo jogo) {

                this.stage = stage;
                this.jogo = jogo;

                // TÍTULO
                Label titulo = new Label("TRIPLE TRIAD");

                titulo.setStyle(
                                "-fx-font-size: 16px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-text-fill: #E7C987;" +
                                                "-fx-font-family: Georgia;");

                // PLACAR
                placar = new Label();

                placar.setStyle(
                                "-fx-text-fill: #AEBACB;" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-font-weight: bold;");

                turno = new Label();

                turno.setStyle(
                                "-fx-text-fill: " + DOURADO + ";" +
                                                "-fx-font-size: 10px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-family: Georgia;");

                VBox topo = new VBox(5);
                topo.setAlignment(Pos.CENTER);
                topo.setPadding(new Insets(5));

                topo.getChildren().addAll(
                                titulo,
                                placar,
                                turno);

                // TABULEIRO 3X3
                tabuleiro = new GridPane();

                tabuleiro.setAlignment(Pos.CENTER);
                tabuleiro.setHgap(5);
                tabuleiro.setVgap(5);

                // INSTRUÇÃO
                instrucao = new Label(
                                "Selecione uma carta e depois uma posição.");

                instrucao.setStyle(
                                "-fx-text-fill: #AEBACB;" +
                                                "-fx-font-size: 14px;");

                // MÃO DO PLAYER 1 - LADO ESQUERDO
                maoPlayerOne = new VBox(4);
                maoPlayerOne.setAlignment(Pos.CENTER);
                maoPlayerOne.setPadding(new Insets(5));

                // MÃO DO PLAYER 2 - LADO DIREITO
                maoPlayerTwo = new VBox(4);
                maoPlayerTwo.setAlignment(Pos.CENTER);
                maoPlayerTwo.setPadding(new Insets(5));

                Label tituloPlayer1 = new Label("PLAYER 1");
                tituloPlayer1.setStyle(
                                "-fx-text-fill: " + DOURADO + ";" +
                                                "-fx-font-size: 18px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-family: Georgia;");

                Label tituloPlayer2 = new Label("PLAYER 2");
                tituloPlayer2.setStyle(
                                "-fx-text-fill: " + DOURADO + ";" +
                                                "-fx-font-size: 18px;" +
                                                "-fx-font-weight: bold;" +
                                                "-fx-font-family: Georgia;");

                // PAINEL DO PLAYER 1
                VBox painelEsquerdo = new VBox(12);
                painelEsquerdo.setAlignment(Pos.CENTER);
                painelEsquerdo.setPrefWidth(250);

                painelEsquerdo.getChildren().addAll(
                                tituloPlayer1,
                                maoPlayerOne);

                // PAINEL DO PLAYER 2
                VBox painelDireito = new VBox(12);
                painelDireito.setAlignment(Pos.CENTER);
                painelDireito.setPrefWidth(250);

                painelDireito.getChildren().addAll(
                                tituloPlayer2,
                                maoPlayerTwo);

                // ÁREA CENTRAL
                HBox areaCentral = new HBox(20);

                areaCentral.setAlignment(Pos.CENTER);
                areaCentral.setPadding(new Insets(0));

                areaCentral.getChildren().addAll(
                                painelEsquerdo,
                                tabuleiro,
                                painelDireito);

                VBox parteInferior = new VBox(12);

                parteInferior.setAlignment(Pos.CENTER);
                parteInferior.setPadding(new Insets(10));

                parteInferior.getChildren().addAll(
                                instrucao);

                // ORGANIZAÇÃO PRINCIPAL
                BorderPane layout1 = new BorderPane();

                layout1.setTop(topo);
                layout1.setCenter(areaCentral);
                layout1.setBottom(parteInferior);

                LinearGradient gradiente = new LinearGradient(
                                0, 0, 1, 1,
                                true,
                                CycleMethod.NO_CYCLE,
                                new Stop(0, Color.web("#2e1117")),
                                new Stop(1, Color.web("#101827")));

                layout1.setBackground(
                                new Background(
                                                new BackgroundFill(
                                                                gradiente,
                                                                CornerRadii.EMPTY,
                                                                Insets.EMPTY)));

                Scene cena = new Scene(layout1, 900, 700);

                stage.setTitle("Triple Triad - Partida");
                stage.setScene(cena);
                stage.setResizable(false);
                stage.show();

                atualizarTela();
        }

        // ATUALIZA TODA A INTERFACE
        private void atualizarTela() {

                if (jogo.partidaFinalizada()) {
                        finalizarPartida();
                        return;
                }

                atualizarPlacar();
                atualizarTabuleiro();
                atualizarMaos();

                turno.setText(
                                "VEZ DE: " + jogo.getCurrentPlayer().getNome().toUpperCase());
        }

        // ATUALIZA O PLACAR
        private void atualizarPlacar() {

                placar.setText(
                                "  " + jogo.getPlayerOne().getPontuacao() +
                                                "  X  " +
                                                jogo.getPlayerTwo().getPontuacao());
        }

        // DESENHA O TABULEIRO
        private void atualizarTabuleiro() {

                tabuleiro.getChildren().clear();

                for (int linha = 0; linha < 3; linha++) {

                        for (int coluna = 0; coluna < 3; coluna++) {

                                Posicao posicao = jogo.getTabuleiro()
                                                .getPosicao(linha, coluna);

                                Button posicaoButton = new Button();

                                posicaoButton.setPrefSize(90, 105);
                                posicaoButton.setMinSize(90, 105);
                                posicaoButton.setMaxSize(90, 105);

                                if (posicao.getCarta() != null) {

                                        Carta carta = posicao.getCarta();
                                        Jogador dono = posicao.getProprietario();

                                        posicaoButton.setGraphic(
                                                        criarCartaVisual(carta, dono));

                                        posicaoButton.setDisable(true);

                                        posicaoButton.setStyle(
                                                        "-fx-background-color: transparent;" +
                                                                        "-fx-padding: 0;");

                                } else {

                                        posicaoButton.setText("+");

                                        posicaoButton.setStyle(
                                                        "-fx-background-color: #26313D;" +
                                                                        "-fx-text-fill: #8B95A3;" +
                                                                        "-fx-font-size: 35px;" +
                                                                        "-fx-border-color: " + DOURADO + ";" +
                                                                        "-fx-border-width: 2;" +
                                                                        "-fx-background-radius: 8;" +
                                                                        "-fx-border-radius: 8;" +
                                                                        "-fx-cursor: hand;");

                                        final int l = linha;
                                        final int c = coluna;

                                        posicaoButton.setOnAction(event -> {

                                                if (cartaSelecionada == null) {

                                                        instrucao.setText(
                                                                        "Primeiro selecione uma carta da sua mão.");

                                                        return;
                                                }

                                                boolean sucesso = jogo.jogarCarta(
                                                                cartaSelecionada,
                                                                l,
                                                                c);

                                                if (sucesso) {

                                                        cartaSelecionada = null;

                                                        instrucao.setText(
                                                                        "Carta posicionada com sucesso!");

                                                        atualizarTela();

                                                } else {

                                                        instrucao.setText(
                                                                        "Não foi possível realizar essa jogada.");
                                                }
                                        });
                                }

                                tabuleiro.add(posicaoButton, coluna, linha);
                        }
                }
        }

        // ATUALIZA A MÃO DO JOGADOR ATUAL

        private void atualizarMaos() {

                maoPlayerOne.getChildren().clear();
                maoPlayerTwo.getChildren().clear();

                // CARTAS DO PLAYER 1
                for (Carta carta : jogo.getPlayerOne().getCartas()) {

                        VBox visual = criarCartaVisual(
                                        carta,
                                        jogo.getPlayerOne());

                        // Só permite selecionar se for o turno do Player 1
                        if (jogo.getCurrentPlayer() == jogo.getPlayerOne()) {

                                visual.setOnMouseClicked(event -> {

                                        cartaSelecionada = carta;

                                        instrucao.setText(
                                                        "Carta selecionada: " + carta.getNome()
                                                                        + ". Escolha uma posição no tabuleiro.");

                                        atualizarMaos();
                                });
                        }

                        if (carta == cartaSelecionada) {
                                visual.setStyle(
                                                visual.getStyle() +
                                                                "-fx-border-color: white;" +
                                                                "-fx-border-width: 4;");
                        }

                        maoPlayerOne.getChildren().add(visual);
                }

                // CARTAS DO PLAYER 2
                for (Carta carta : jogo.getPlayerTwo().getCartas()) {

                        VBox visual = criarCartaVisual(
                                        carta,
                                        jogo.getPlayerTwo());

                        // Só permite selecionar se for o turno do Player 2
                        if (jogo.getCurrentPlayer() == jogo.getPlayerTwo()) {

                                visual.setOnMouseClicked(event -> {

                                        cartaSelecionada = carta;

                                        instrucao.setText(
                                                        "Carta selecionada: " + carta.getNome()
                                                                        + ". Escolha uma posição no tabuleiro.");

                                        atualizarMaos();
                                });
                        }

                        if (carta == cartaSelecionada) {
                                visual.setStyle(
                                                visual.getStyle() +
                                                                "-fx-border-color: white;" +
                                                                "-fx-border-width: 4;");
                        }

                        maoPlayerTwo.getChildren().add(visual);
                }
        }

        // CRIA A REPRESENTAÇÃO VISUAL DE UMA CARTA
        private VBox criarCartaVisual(Carta carta, Jogador dono) {

                Label nome = new Label(carta.getNome());

                Label cima = new Label(
                                carta.retornarValor(carta.getUp()));

                Label esquerda = new Label(
                                carta.retornarValor(carta.getLeft()));

                Label direita = new Label(
                                carta.retornarValor(carta.getRight()));

                Label baixo = new Label(
                                carta.retornarValor(carta.getDown()));

                Label tipo = new Label(carta.getTipo());

                GridPane valores = new GridPane();

                valores.setAlignment(Pos.CENTER);
                valores.setHgap(6);
                valores.setVgap(0);

                valores.add(cima, 1, 0);
                valores.add(esquerda, 0, 1);
                valores.add(direita, 2, 1);
                valores.add(baixo, 1, 2);

                String cor = dono == jogo.getPlayerOne() ? AZUL : VERMELHO;

                VBox visual = new VBox(1);

                visual.setAlignment(Pos.CENTER);
                visual.setPrefSize(90, 105);
                visual.setMinSize(90, 105);
                visual.setMaxSize(90, 105);

                visual.getChildren().addAll(
                                nome,
                                valores,
                                tipo);

                visual.setStyle(
                                "-fx-background-color: " + cor + ";" +
                                                "-fx-border-color: " + DOURADO + ";" +
                                                "-fx-border-width: 2;" +
                                                "-fx-border-radius: 8;" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-padding: 3;");

                nome.setStyle(
                                "-fx-text-fill: " + DOURADO + ";" +
                                                "-fx-font-size: 11px;" +
                                                "-fx-font-weight: bold;");

                tipo.setStyle(
                                "-fx-text-fill: " + DOURADO + ";" +
                                                "-fx-font-size: 9px;");

                String estiloValor = "-fx-text-fill: white;" +
                                "-fx-font-size: 14px;" +
                                "-fx-font-weight: bold;";

                cima.setStyle(estiloValor);
                baixo.setStyle(estiloValor);
                esquerda.setStyle(estiloValor);
                direita.setStyle(estiloValor);

                return visual;
        }

        // FINALIZAÇÃO
        private void finalizarPartida() {

                atualizarPlacar();
                atualizarTabuleiro();

                Jogador vencedor = jogo.getVencedor();

                Alert alerta = new Alert(Alert.AlertType.INFORMATION);

                alerta.setTitle("Fim de jogo");
                alerta.setHeaderText("PARTIDA FINALIZADA!");

                alerta.setContentText(
                                "Vencedor: " + vencedor.getNome() +
                                                "\n\n" +
                                                jogo.getPlayerOne().getNome() + ": " +
                                                jogo.getPlayerOne().getPontuacao() +
                                                "\n" +
                                                jogo.getPlayerTwo().getNome() + ": " +
                                                jogo.getPlayerTwo().getPontuacao());

                alerta.showAndWait();
        }
}
