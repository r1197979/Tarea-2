package org.example.juegodados;

import java.util.Random;

public class Dado
{
    //ATRIBUTOS
    private int caras;
    private int caraActual;

    //CONSTRUCTOR
    public Dado(){
        caras= 6;
        lanzar();
    }


    public Dado(int cantidadCaras){
        caras= cantidadCaras;
        lanzar();
    }
    public int getcaras(){
        return caras;
    }


    public int getCaraActual(){
        return caraActual;
    }
    public int lanzar(){
        Random rmd= new Random();
        caraActual= rmd.nextInt(caras)+1;
        return caraActual;
    }
    public String toString(){
        return("Dado: "+caraActual);
    }
}
