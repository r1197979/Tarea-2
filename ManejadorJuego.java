package org.example.juegodados;

import org.example.juegodados.Juego3Dados;
import org.example.juegodados.Jugador;

public class ManejadorJuego {

    private Juego3Dados juego3Dados;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador jugador3;
    private Jugador jugador4;
    private int numeroDeRondas;
    private Jugador ganador;
    private int turnoJugador;
    private int turnosTotales= 0;

    public ManejadorJuego() {
        juego3Dados = new Juego3Dados();
        jugador1 = new Jugador("roberta");
        jugador2 = new Jugador("ivanna");
        jugador3 = new Jugador("pineda");
        jugador4 = new Jugador("diaz");
        numeroDeRondas = 3;
        turnoJugador = 0;
    }
    ManejadorJuego(int numeroDeRondas) {
        juego3Dados = new Juego3Dados();
        turnoJugador = 0;
        jugador1 = new Jugador("roberta");
        jugador2 = new Jugador("ivanna");
        jugador3 = new Jugador("pineda");
        jugador4 = new Jugador("diaz");
        this.numeroDeRondas = numeroDeRondas;
    }

    //no se utiliza
    public void iniciarJuego() {
        int numRondas = numeroDeRondas;

        do{
            System.out.println("RONDA : " + (numRondas));
            jugar(jugador1);
            jugar(jugador2);
            jugar(jugador3);
            jugar(jugador4);
            numRondas--;
            mostrarRonda();
        }while(numRondas > 0);

        Jugador ganador= getGanador();
        System.out.println("Ganador: " + ganador);
    }

    //no se utiliza
    public void jugar(Jugador jugador) {
        juego3Dados.lanzar3Dados();
        jugador.setPuntos(jugador.getPuntos() + juego3Dados.suma3Dados());
        System.out.println(juego3Dados.misDados());
        if (juego3Dados.haGanado()) {
            jugador.incrementarRondasGanadas();
        }
    }

    public void jugar() {

        if(turnosTotales >= numeroDeRondas*4){
            return;
        }
        Jugador jugador=null;
        switch (turnoJugador){
            case 0: jugador = jugador1; break;
            case 1: jugador = jugador2; break;
            case 2: jugador = jugador3; break;
            case 3: jugador = jugador4; break;
        }

        juego3Dados.lanzar3Dados();

        jugador.setPuntos(jugador.getPuntos()+juego3Dados.suma3Dados());
        System.out.println(juego3Dados.misDados() );
        if (juego3Dados.haGanado()) {
            jugador.incrementarRondasGanadas();
        }
        turnoJugador++;
        turnosTotales++;

        if(turnoJugador== 4){
            turnoJugador=0;
        }
    }

    public int getRondaActual() {
        return turnosTotales;
    }
    public Jugador getGanador() {
        Jugador jugadorGanador = jugador1;
        if (jugador2.getRondasGanadas() > jugadorGanador.getRondasGanadas()) {
            jugadorGanador = jugador2;
        }

        if (jugador3.getRondasGanadas() > jugadorGanador.getRondasGanadas()) {
            jugadorGanador = jugador3;
        }

        if (jugador4.getRondasGanadas() > jugadorGanador.getRondasGanadas()) {
            jugadorGanador = jugador4;
        }

        System.out.println("El jugador con más rondas ganadas es: " + jugadorGanador.getNombre() +
                " con " + jugadorGanador.getRondasGanadas() + " rondas.");

        return jugadorGanador;

    }



    public String mostrarRonda() {
        System.out.println(jugador1);
        System.out.println(jugador2);
        System.out.println(jugador3);
        System.out.println(jugador4);
        return jugador1.toString();
    }

    public void resetearRonda() {
        turnoJugador=0;
    }

    public int getNumeroDeRondas() {
        return numeroDeRondas;
    }

    public Juego3Dados getJuego3Dados() {
        return juego3Dados;
    }

    public Jugador getJugador1() {
        return jugador1;
    }

    public Jugador getJugador2() {
        return jugador2;
    }

    public Jugador getJugador3() {
        return jugador3;
    }

    public Jugador getJugador4() {
        return jugador4;
    }

    public static void main(String[] args) {
        ManejadorJuego mj = new ManejadorJuego();
        mj.iniciarJuego();
    }
}
