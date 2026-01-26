package Interfaz;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Ventana extends JFrame {

    public static final int ancho = 800;
    public static final int alto = 800;

    Ventana(){
        //this.setSize(600,600);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        Lienzo lienzo = new Lienzo();
        this.add(lienzo);

        this.pack();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        JPanel panel = new JPanel();

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyChar() == 'w'){
                    lienzo.mueveAdelante();
                }
                if(e.getKeyChar() == 's'){
                    lienzo.mueveAtras();
                }

                lienzo.paintComponent(getGraphics());
            }
        });

    }

    public static void main(String[] args) {
        new Ventana();
    }
}
