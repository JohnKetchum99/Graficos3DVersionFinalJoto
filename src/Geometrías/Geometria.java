package Geometrías;

import java.awt.*;

public abstract class Geometria {
    public void hola(){
        System.out.println("Hola pendejos");
    }

    public abstract void pintate(Graphics2D g2d);
    public abstract void muevete(Vector vector);
    public abstract void gira(double[] angulos, Punto centroGiro);

    public static void main(String[] args) {

    }
}
