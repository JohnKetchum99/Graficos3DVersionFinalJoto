package Interfaz;

import Geometrías.Cuerpos.Cubo;
import Geometrías.Punto;
import Geometrías.Vector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Lienzo extends JPanel{

    private final Escena escena;

    Lienzo(){
        this.escena = new Escena();

        this.setPreferredSize(new Dimension(Ventana.ancho, Ventana.alto));

        this.requestFocus();
    }

    @Override
    protected void paintComponent(Graphics g){

        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0,0,Ventana.ancho,Ventana.alto);

        escena.pintate(g2d);

    }

    public void mueveAdelante() {
        escena.muevete(new Vector(0,0,0.2));
    }

    public void mueveAtras() {
       escena.muevete(new Vector(0,0,-0.2));
    }

    public void mueveDerecha() {
        escena.muevete(new Vector(-0.2,0,0));
    }

    public void mueveIzquierda() {
        escena.muevete(new Vector(0.2,0,0));
    }

    public void mueveArriba() {
        escena.muevete(new Vector(0,-0.2,0));
    }

    public void mueveAbajo() {
        escena.muevete(new Vector(0,0.2,0));
    }

    public void rotaIzquierda() {
        escena.rota(new Vector(0,0.2,0));
    }

    public void rotaDerecha() {
        escena.rota(new Vector(0,-0.2,0));
    }
}
