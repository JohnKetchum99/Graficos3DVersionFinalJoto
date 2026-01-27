package Interfaz;

import Geometrías.Cuerpos.Cubo;
import Geometrías.Punto;
import Geometrías.Vector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Lienzo extends JPanel{

    Lienzo(){


        this.setPreferredSize(new Dimension(Ventana.ancho, Ventana.alto));


    }

    Cubo cubo = new Cubo(new Punto(0,0,0), 1.0);
    Punto punto = new Punto(0,0,0);
    //Punto punto2 = new Punto(1,1,3);
    //Punto punto3 = new Punto(10,5,5);

    @Override
    protected void paintComponent(Graphics g){

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0,0,Ventana.ancho,Ventana.alto);

        punto.pintate(g2d);
        //punto2.pintate(g2d);
        //punto3.pintate(g2d);
        cubo.pintate(g2d);

    }

    public void mueveAdelante() {
        punto.muevete(new Vector(0,0,0.2));
        //punto2.muevete(new Vector(0,0,0.2));
        //punto3.muevete(new Vector(0,0,0.2));
        cubo.muevete(new Vector(0,0,0.2));
    }

    public void mueveAtras() {
        punto.muevete(new Vector(0,0,-0.2));
        //punto2.muevete(new Vector(0,0,-0.2));
        //punto3.muevete(new Vector(0, 0, -0.2));
        cubo.muevete(new Vector(0,0,-0.2));
    }

}
