package Interfaz;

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

    Punto punto = new Punto(0,0,3);
    Punto punto2 = new Punto(1,1,3);

    @Override
    protected void paintComponent(Graphics g){

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0,0,Ventana.ancho,Ventana.alto);

        punto.pintate(g2d);
        punto2.pintate(g2d);

    }

    public void mueveAdelante() {
        punto.muevete(new Vector(0,0,0.2));
        punto2.muevete(new Vector(0,0,0.2));
    }

    public void mueveAtras() {
        punto.muevete(new Vector(0,0,-0.2));
        punto2.muevete(new Vector(0,0,-0.2));
    }

}
