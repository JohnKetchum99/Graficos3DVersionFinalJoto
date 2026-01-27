package Geometrías;

import Interfaz.Ventana;

import java.awt.*;

public class Punto extends Geometria {
    private double x, y, z;

    private double xPantalla, yPantalla;

    public Punto(double x, double y, double z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double x(){
        return this.x;
    }
    public double y(){
        return this.y;
    }
    public double z(){
        return this.z;
    }

    public int xPantalla(){
        return (int) this.xPantalla;
    }

    int yPantalla(){
        return (int) this.yPantalla;
    }

    @Override
    public void pintate(Graphics2D g2d) {

        g2d.setColor(Color.PINK);

        xPantalla = this.x/(this.z);
        yPantalla = this.y/(this.z);

        xPantalla = (Ventana.ancho/10.0 * xPantalla + (double) Ventana.ancho /2);
        yPantalla = (Ventana.alto/10.0 * yPantalla + (double) Ventana.alto /2);
        yPantalla = Ventana.alto - yPantalla;

        if(z < 0){
            return;
        }

        g2d.fillOval((int) xPantalla - 10, (int) yPantalla - 10, 20, 20);
    }

    @Override
    public void muevete(Vector vector) {
        this.x += vector.x();
        this.y += vector.y();
        this.z += vector.z();
    }

    @Override
    public void gira(double[] angulos, Punto centroGiro) {

    }
}
