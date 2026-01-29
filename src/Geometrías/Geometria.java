package Geometrías;

import java.awt.*;

public abstract class Geometria {
    public void hola(){
        System.out.println("Hola");
    }

    public abstract void pintate(Graphics2D g2d);
    public abstract void muevete(Vector vector);

    public void gira(double[] angulos, Punto centroGiro){

    }

    public final void gira(Vector vector, Punto centroGiro){
        double[] angulos = new double[3];
        angulos[0] = vector.x();
        angulos[1] = vector.y();
        angulos[2] = vector.z();
        gira(angulos, centroGiro);
    }

    public abstract void proyectate(Camara camara);

    public static void main(String[] args) {

    }
}
