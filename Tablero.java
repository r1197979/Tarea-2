package org.example.juegodados;

import javafx.scene.layout.BorderPane;

public class Tablero extends BorderPane {

    private JugadorUI ui1;
    private JugadorUI ui2;
    private JugadorUI ui3;
    private JugadorUI ui4;
    Juego3Dados juego3Dados;
    private CentroTablero centroTablero;

    // CONTRUCTOR
    public Tablero(Jugador j1, Jugador j2, Jugador j3, Jugador j4,Juego3Dados juego) {
        ui1 = new JugadorUI(j1);
        ui2 = new JugadorUI(j2);
        ui3 = new JugadorUI(j3);
        ui4 = new JugadorUI(j4);


        centroTablero= new CentroTablero(juego);
        juego3Dados= juego;
        this.setTop(ui1);
        this.setBottom(ui3);
        this.setLeft(ui2);
        this.setRight(ui4);
        this.setCenter(centroTablero);
    }

    //getters
    public JugadorUI getUi1(){
        return ui1;
    }
    public JugadorUI getUi2(){
        return ui2;
    }
    public JugadorUI getUi3(){
        return ui3;
    }
    public JugadorUI getUi4(){
        return ui4;
    }

    //getter de centro tablero
    public CentroTablero getCentroTablero(){
        return centroTablero;
    }
}
