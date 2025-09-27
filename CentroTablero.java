package org.example.juegodados;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class CentroTablero extends HBox {

    private Juego3Dados juego3Dados;
    private DadoUI dadoUI1;
    private DadoUI dadoUI2;
    private DadoUI dadoUI3;
    Button lanzar = new Button("Lanzar");
    private Label labelGanador= new  Label();

    // CONSTRUCTOR
    public CentroTablero(Juego3Dados juego3Dados) {

        this.juego3Dados = juego3Dados;
        dadoUI1 = new DadoUI();
        dadoUI2 = new DadoUI();
        dadoUI3 = new DadoUI();
        labelGanador = new Label();

        this.getChildren().addAll(lanzar,dadoUI1, dadoUI2, dadoUI3,labelGanador);
    }
    public Button getLanzar() {
        return lanzar;
    }

    public void cambiarEmojis(int valor1,int valor2, int valor3) {
        dadoUI1.cambiarEmojis(valor1);
        dadoUI2.cambiarEmojis(valor2);
        dadoUI3.cambiarEmojis(valor3);
    }

    public Label getLabelGanador() {return labelGanador;}
}
