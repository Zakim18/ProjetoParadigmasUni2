package app;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;


public class App extends Application {
    @Override
    public void start(Stage stage) {
        Tabuleiro tabuleiro = new Tabuleiro();
        GridPane grade = new GridPane();
        grade.setHgap(8);
        grade.setVgap(8);
        grade.setPadding(new Insets(20));
        grade.setAlignment(Pos.CENTER);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Button celula = new Button("vazio");
                celula.setPrefSize(110, 140);
                final int linha = i, coluna = j;
                celula.setOnAction(e -> System.out.println("Clicou em " + linha + "," + coluna));
                grade.add(celula, coluna, linha);
            }
        }

        stage.setScene(new Scene(grade, 450, 520));
        stage.setTitle("Meu jogo de cartas");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
