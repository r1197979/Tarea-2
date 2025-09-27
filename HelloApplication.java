package org.example.juegodados;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.awt.*;
import java.io.IOException;

public class HelloApplication extends Application {
    ControlJuego3Dados controlJuego3Dados;
    @Override
    public void start(Stage stage) throws IOException {

        double screenWidth = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
        double screenHeight = Toolkit.getDefaultToolkit().getScreenSize().getHeight();

        Scene scene = new Scene(createSceneStageTablero(), screenWidth, screenHeight);
        stage.setTitle("Juego de los tres dados");
        stage.setScene(scene);
        stage.show();
    }

    private BorderPane crearTablero() {
        Jugador j1= new Jugador("roberta");
        Jugador j2= new Jugador("ivanna");
        Jugador j3= new Jugador("pineda");
        Jugador j4= new Jugador("diaz");
        Juego3Dados juego3Dados= new Juego3Dados();

        Tablero tablero= new Tablero(j1,j2,j3,j4,juego3Dados);
        return tablero;
    }

    private BorderPane createSceneStageTablero(){
      controlJuego3Dados = new ControlJuego3Dados();
        return controlJuego3Dados.getTablero();
    }

    public static void main(String[] args){
        launch();
    }

}
