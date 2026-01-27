package Geometrías.Cuerpos;

import Geometrías.Arista;
import Geometrías.Geometria;
import Geometrías.Punto;
import Geometrías.Vector;

import java.awt.*;

public abstract class Cuerpo extends Geometria {

    protected final Punto[] puntos;

    protected final Arista[] aristas;

    Cuerpo(Punto[] puntos, Arista[] aristas){
        this.puntos = puntos;
        this.aristas = aristas;
    }

    Cuerpo(int numPuntos, int numAristas){

        this.puntos = new Punto[numPuntos];
        this.aristas = new Arista[numAristas];
    }

    @Override
    public void pintate(Graphics2D g2d) {

        for(int i = 0; i < this.puntos.length; i++){
            this.puntos[i].pintate(g2d);
        }

        for(int i = 0; i < this.aristas.length; i++){
            this.aristas[i].pintate(g2d);
        }

    }

    @Override
    public void muevete(Vector vector) {

        for(int i = 0; i < this.puntos.length; i++){
            this.puntos[i].muevete(vector);
        }

    }

    @Override
    public void gira(double[] angulos, Punto centroGiro) {
        for(int i = 0; i < this.puntos.length; i++){
            this.puntos[i].gira(angulos, centroGiro);
        }
    }

}
