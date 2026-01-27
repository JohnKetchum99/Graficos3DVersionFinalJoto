package Interfaz;

import Geometrías.Cuerpos.Cubo;
import Geometrías.Geometria;
import Geometrías.Punto;
import Geometrías.Vector;

import java.awt.*;
import java.util.ArrayList;

public class Escena {

    private final ArrayList<Geometria> listaGeometrias = new ArrayList<>();

    Escena(){
        Cubo cubo = new Cubo(new Punto(0,0,10), 1.0);
        Cubo cubo2 = new Cubo(new Punto(0,2,10),0.5);
        Punto punto = new Punto(0,0,1);
        Punto punto2 = new Punto(1,1,1);

        listaGeometrias.add(cubo);
        listaGeometrias.add(cubo2);
    }

    public void pintate(Graphics2D g2d){
        for(int i = 0; i < listaGeometrias.size(); i++){
         listaGeometrias.get(i).pintate(g2d);
        }
    }

    public void muevete(Vector v){
        for(int i = 0; i < listaGeometrias.size(); i++){
            listaGeometrias.get(i).muevete(v);
        }
    }

    public void rota(Vector v) {
        for(int i = 0; i < listaGeometrias.size(); i++){
            listaGeometrias.get(i).gira(v, new Punto(0,0,0));
        }
    }
}
