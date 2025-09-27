package org.example.juegodados;

public class Juego3Dados {

    private Dado dado1;
    private Dado dado2;
    private Dado dado3;

    public Juego3Dados(){
        dado1= new Dado();
        dado2= new Dado();
        dado3= new Dado();
    }

    public void lanzar3Dados(){
        dado1.lanzar();
        dado2.lanzar();
        dado3.lanzar();
    }
    public boolean sonLos3Iguales(){
        if(dado1.getCaraActual()==dado2.getCaraActual() && dado2.getCaraActual()==dado3.getCaraActual()){
            return true;
        }else{
            return false;
        }
    }
    public int suma3Dados(){
        return dado1.getCaraActual()+dado2.getCaraActual()+dado3.getCaraActual();
    }

    public boolean haGanado(){
        if(suma3Dados() >14){
            return true;
        }else if(sonLos3Iguales()){
            return true;
        }else{
            return false;
        }
    }

    //GETTERS DE VALOR DE DADO
    public int getValorDado1(){
        return dado1.getCaraActual();
    }
    public int getValorDado2(){
        return dado2.getCaraActual();
    }
    public int getValorDado3(){
        return dado3.getCaraActual();
    }

    public String misDados(){
        return "Dado1: "+dado1.getCaraActual()+"Dado2: "+dado2.getCaraActual()+"Dado3: "+dado3.getCaraActual();
    }
}
