package Geometrías;

import java.awt.*;

public class Arista extends Geometria {

    private final Punto punto1;
    private final Punto punto2;

    public Arista(Punto punto1, Punto punto2){
        this.punto1 = punto1;
        this.punto2 = punto2;
    }

    @Override
    public void pintate(Graphics2D g2d) {
        int x1 = punto1.xPantalla();
        int y1 = punto1.yPantalla();

        int x2 = punto2.xPantalla();
        int y2 = punto2.yPantalla();

        if(punto1.z() < 0 && punto2.z() < 0){
            return;
        }

        g2d.setColor(Color.WHITE);
        g2d.drawLine(x1,y1,x2,y2);
    }

    @Override
    public void muevete(Vector vector) {
        punto1.muevete(vector);
        punto2.muevete(vector);
    }

    @Override
    public void gira(double[] angulos, Punto centroGiro) {

    }

    @Override
    public void proyectate(Camara camara) {

    }
}
