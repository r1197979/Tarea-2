package org.example.juegodados;
import org.example.juegodados.ManejadorJuego;

import java.awt.event.MouseEvent;

public class ControlJuego3Dados {

    private ManejadorJuego manejadorJuego;
    private Tablero tablero;



    public ControlJuego3Dados() {
        manejadorJuego = new ManejadorJuego();
        tablero = new Tablero(manejadorJuego.getJugador1(), manejadorJuego.getJugador2(),
                manejadorJuego.getJugador3(), manejadorJuego.getJugador4(), manejadorJuego.getJuego3Dados());


        tablero.getCentroTablero().getLanzar().setOnMouseClicked(MouseEvent -> {
            jugar();

            tablero.getCentroTablero().cambiarEmojis(manejadorJuego.getJuego3Dados().getValorDado1(),
                    manejadorJuego.getJuego3Dados().getValorDado2(),
                    manejadorJuego.getJuego3Dados().getValorDado3());

        });

        if(manejadorJuego.getRondaActual() == manejadorJuego.getNumeroDeRondas()){
            tablero.getCentroTablero().getLanzar().setVisible(false);
            buscarGanador();
        }
    }



    public void jugar(){

        manejadorJuego.jugar();

        if(manejadorJuego.getRondaActual() == manejadorJuego.getNumeroDeRondas()*4){
            buscarGanador();
            finalizarJuego();
        }

        int turno = manejadorJuego.getRondaActual();

        if (turno==1 || turno==5 || turno==9) {
            tablero.getUi1().updatePuntos(manejadorJuego.getJugador1().getPuntos());
        } else if (turno==2 || turno==6 || turno==10) {
            tablero.getUi2().updatePuntos(manejadorJuego.getJugador2().getPuntos());
        } else if (turno==3 || turno==7 || turno==11) {
            tablero.getUi3().updatePuntos(manejadorJuego.getJugador3().getPuntos());
        } else{
            tablero.getUi4().updatePuntos(manejadorJuego.getJugador4().getPuntos());
        }

//        switch(manejadorJuego.getRondaActual()-1){
//            case 0:
//                tablero.getUi1().updatePuntos(manejadorJuego.getJugador1().getPuntos());
//                break;
//            case 1:
//                tablero.getUi2().updatePuntos(manejadorJuego.getJugador2().getPuntos());
//                break;
//            case 2:
//                tablero.getUi3().updatePuntos(manejadorJuego.getJugador3().getPuntos());
//                break;
//            case 3:
//                tablero.getUi4().updatePuntos(manejadorJuego.getJugador4().getPuntos());
//                break;
//
//        }
      }

    public Tablero getTablero() { return tablero;}


    public void buscarGanador(){
        String resultadoGanador;

        int puntosj1= manejadorJuego.getJugador1().getPuntos();
        int puntosj2= manejadorJuego.getJugador2().getPuntos();
        int puntosj3= manejadorJuego.getJugador3().getPuntos();
        int puntosj4= manejadorJuego.getJugador4().getPuntos();

        if(puntosj1>puntosj2 && puntosj1>puntosj3 && puntosj1>puntosj4){
            resultadoGanador= "Ha ganado j1";
        }else if(puntosj2>puntosj1 && puntosj2>puntosj3 && puntosj2>puntosj4){
            resultadoGanador= "Ha ganado j2";
        }else if(puntosj3>puntosj1 && puntosj3>puntosj2 && puntosj3>puntosj4){
            resultadoGanador= "Ha ganado j3";
        }else if(puntosj4>puntosj1 && puntosj4>puntosj2 && puntosj4>puntosj3){
            resultadoGanador= "Ha ganado j4";
        }else{
            resultadoGanador= "Empate entre jugadores";
        }

        tablero.getCentroTablero().getLabelGanador().setText(resultadoGanador);
        tablero.getCentroTablero().getLabelGanador().setStyle("-fx-font-size: 32px; -fx-font-weight: bold;");

        finalizarJuego();
    }

    public void finalizarJuego(){
        tablero.getCentroTablero().getLanzar().setVisible(false);
    }

}
