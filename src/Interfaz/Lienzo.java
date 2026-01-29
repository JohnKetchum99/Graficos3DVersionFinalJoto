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
        escena.mueveteAdelante();
    }

    public void mueveAtras() {
       escena.mueveteAtras();
    }

    public void mueveDerecha() {
        escena.mueveteDerecha();
    }

    public void mueveIzquierda() {
        escena.mueveteIzquierda();
    }

    public void mueveArriba(){
        escena.mueveteArriba();
    }

    public void mueveAbajo() {
        escena.mueveteAbajo();
    }

    public void rotaIzquierda() {
        escena.rotaIzquierda();
    }

    public void rotaDerecha() {
        escena.rotaDerecha();
    }

    public void reinicia(){
        escena.reinicia();
    }
}
