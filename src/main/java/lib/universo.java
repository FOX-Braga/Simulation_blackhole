/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lib;
import java.awt.*;
import javax.swing.*;
import javax.swing.Timer;

import lib.*;
import java.util.ArrayList;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.*;


/**
 *
 * @author sadbo
 */
public class universo extends JPanel implements MouseListener {
           ArrayList<particula_lux> particulas = new ArrayList<>();
           black_hole bh = new black_hole(400, 300);

          
          

   public universo(){
       setBackground(Color.BLACK);
        addMouseListener(this);
                 for (int i = 0; i < 7000; i++) {
        double angulo = Math.random() * 2 * Math.PI;
        
        double raioOrbita = 80 + Math.random() * 200; 

        double px = bh.x + Math.cos(angulo) * raioOrbita;
        double py = bh.y + Math.sin(angulo) * raioOrbita;

       
        double velocidadeBase = Math.sqrt(bh.massa / raioOrbita) * 0.5; 
        double vx = -Math.sin(angulo) * velocidadeBase;
        double vy = Math.cos(angulo) * velocidadeBase;

        particulas.add(new particula_lux(px, py, vx, vy, 1));
    }
        Timer timer = new Timer(16, e -> {
            
            for ( particula_lux p : particulas){
                bh.atrair(p);
                p.mover();
            }
            repaint();
        });
        timer.start();
   }
    public void mousePressed(MouseEvent e){
        particula_lux p = new particula_lux(
        e.getX(),
        e.getY(),
        2,
        0,
        1
        );
        particulas.add(p);
        
    }
    public void mouseReleased(MouseEvent e) {}
    public void mouseClicked(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
    
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
               
               
        bh.desenhar(g);
        for(particula_lux p : particulas){
            p.desenhar(g,bh);
        }
    }
}
