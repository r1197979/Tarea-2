package org.example.juegodados;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class JugadorUI extends VBox {

    private Jugador jugador;
    private Label nombreLabel;
    private Label puntosLabel;

    // CONSTRUCTOR
    public JugadorUI(Jugador jugador){
        this.jugador = jugador;

        nombreLabel= new Label();
        puntosLabel= new Label();

        nombreLabel.setText(jugador.getNombre());
        puntosLabel.setText(jugador.getPuntos()+"");

        this.setSpacing(5);
        this.setStyle("-fx-alignment: center;-fx-padding:10;-fx-border-color:lightgray; "+
                "-fx-border-width:1; -fx-background-color: #D7FAE9;");

        nombreLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        puntosLabel.setStyle("-fx-font-size: 24px; -fx-font-fill: #150;");

        this.getChildren().addAll(nombreLabel,puntosLabel);
    }



    public void addPuntos(int puntos){
        int suma= jugador.getPuntos()+puntos;
        jugador.setPuntos(suma);
        puntosLabel.setText(suma+"");
    }

    public void updatePuntos(int puntos){
        puntosLabel.setText(puntos+"");
    }
}
