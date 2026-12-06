package org.example;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.Logic.CronometroLogic;

public class CronometroGUI extends Application {

    private static final String CLASSE_A_CORRER = "a-correr";

    @Override
    public void start(Stage stage) {
        CronometroLogic cronometro = new CronometroLogic();

        Label labelTempo = new Label(formatar(0));
        labelTempo.getStyleClass().add("label-tempo");

        Button btnIniciar = criarBotao("Iniciar", "botao-iniciar");
        Button btnParar = criarBotao("Parar", "botao-parar");
        Button btnReiniciar = criarBotao("Reiniciar", "botao-reiniciar");
        btnParar.setDisable(true);

        Timeline atualizador = new Timeline(new KeyFrame(Duration.millis(100), e ->
                labelTempo.setText(formatar(cronometro.getSegundos()))
        ));
        atualizador.setCycleCount(Timeline.INDEFINITE);

        btnIniciar.setOnAction(e -> {
            cronometro.iniciar();
            atualizador.play();
            if (!labelTempo.getStyleClass().contains(CLASSE_A_CORRER)) {
                labelTempo.getStyleClass().add(CLASSE_A_CORRER);
            }
            btnIniciar.setDisable(true);
            btnParar.setDisable(false);
        });

        btnParar.setOnAction(e -> {
            cronometro.parar();
            atualizador.stop();
            labelTempo.setText(formatar(cronometro.getSegundos()));
            labelTempo.getStyleClass().remove(CLASSE_A_CORRER);
            btnIniciar.setDisable(false);
            btnParar.setDisable(true);
        });

        btnReiniciar.setOnAction(e -> {
            cronometro.reiniciar();
            atualizador.stop();
            labelTempo.setText(formatar(0));
            labelTempo.getStyleClass().remove(CLASSE_A_CORRER);
            btnIniciar.setDisable(false);
            btnParar.setDisable(true);
        });

        HBox painelBotoes = new HBox(12, btnIniciar, btnParar, btnReiniciar);
        painelBotoes.setAlignment(Pos.CENTER);
        painelBotoes.setPadding(new Insets(12, 12, 24, 12));

        BorderPane root = new BorderPane();
        root.setCenter(labelTempo);
        root.setBottom(painelBotoes);

        Scene scene = new Scene(root, 380, 220);
        scene.getStylesheets().add(
                getClass().getResource("/css/styles1.css").toExternalForm()
        );

        stage.setTitle("Cronómetro");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    private static Button criarBotao(String texto, String classeCss) {
        Button botao = new Button(texto);
        botao.getStyleClass().addAll("botao", classeCss);
        return botao;
    }

    private static String formatar(long totalSegundos) {
        long h = totalSegundos / 3600;
        long m = (totalSegundos % 3600) / 60;
        long s = totalSegundos % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }
}
