package Interfaz;

import Geometrías.Camara;
import Geometrías.Cuerpos.Cubo;
import Geometrías.Geometria;
import Geometrías.Punto;
import Geometrías.Vector;

import java.awt.*;
import java.util.ArrayList;

public class Escena {

    private final ArrayList<Geometria> listaGeometrias = new ArrayList<>();
    private final Camara camara;

    Escena(){
        this.camara = new Camara(0,0,0);

        Cubo cubo = new Cubo(new Punto(0,0,10), 1.0);
        Cubo cubo2 = new Cubo(new Punto(0,2,10),0.5);
        Punto punto = new Punto(0,0,1);
        Punto punto2 = new Punto(1,1,1);

        listaGeometrias.add(cubo);
        listaGeometrias.add(cubo2);
    }

    public void pintate(Graphics2D g2d){
        for(int i = 0; i < listaGeometrias.size(); i++){
            listaGeometrias.get(i).proyectate(camara);
        }
        for(int i = 0; i < listaGeometrias.size(); i++){
         listaGeometrias.get(i).pintate(g2d);
        }
    }

    public void mueveteAdelante(){
        this.camara.mueveAdelante();
    }

    public void mueveteAtras(){
        this.camara.mueveAtras();
    }

    public void mueveteArriba(){
        this.camara.mueveArriba();
    }

    public void mueveteAbajo(){
        this.camara.mueveAbajo();
    }

    public void mueveteIzquierda(){
        this.camara.mueveIzquierda();
    }

    public void mueveteDerecha(){
        this.camara.mueveDerecha();
    }

    public void rotaIzquierda() {
        this.camara.rotaIzquierda();
    }

    public void rotaDerecha() {
        this.camara.rotaDerecha();
    }

    public void reinicia(){
        this.camara.reinicia();
    }
}
