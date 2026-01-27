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

    public void rota(double angX, double angY, double angZ){
        rotaX(angX);
        rotaY(angY);
        rotaZ(angZ);
    }

    public void rotaX(double angX){

        //Rotación en X
        double x = this.x;
        double y = this.y * Math.cos(angX) + this.z*Math.sin(angX);
        double z = - this.y * Math.sin(angX) + this.z * Math.cos(angX);

        this.x = x;
        this.y = y;
        this.z = z;
    }
    public void rotaY(double angY){

        //Rotación en Y
        double x = this.x * Math.cos(angY) - this.z * Math.sin(angY);
        double y = this.y;
        double z = this.x * Math.sin(angY) + this.z * Math.cos(angY);

        this.x = x;
        this.y = y;
        this.z = z;
    }
    public void rotaZ(double angZ){

        //Rotación en Z
        double x = this.y * Math.sin(angZ) + this.x * Math.cos(angZ);
        double y = this.y * Math.cos(angZ) - this.x * Math.sin(angZ);
        double z = this.z;

        this.x = x;
        this.y = y;
        this.z = z;
    }

    public final void gira(Vector vector, Punto centroGiro){
        double[] angulos = new double[3];
        angulos[0] = vector.x();
        angulos[1] = vector.y();
        angulos[2] = vector.z();
        gira(angulos, centroGiro);
    }

    public static void main(String[] args) {

    }
}
