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

        TelaInicial tela = new TelaInicial();
        tela.mostrar(stage);

    }

    public static void main(String[] args) {
        launch(args);
    }
}
