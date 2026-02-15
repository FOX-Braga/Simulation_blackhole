/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lib;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.util.ArrayList;
import lib.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.Timer;

/**
 *
 * @author sadbo
 */
public class black_hole {
    double x;
    double y;
    double massa;
    double raio_evento;
    double raio_vizual;
    
    public black_hole(double xInicial, double yInicial ){
        this .x = xInicial;
        this .y = yInicial;
        this .massa = 500;
        this .raio_vizual = 25;
        this .raio_evento = 10;
    }
    
    
    public void atrair(particula_lux p ){
        double dx = x - p.x;
        double dy = y - p.y;
        double distancia = Math.sqrt(dx*dx + dy*dy);
            if(distancia < 1) return;
            double dirx = dx/ distancia;
            double diry = dy / distancia;
            double g = massa;
            double forca = g /(distancia*distancia);
                double ax = dirx * forca;
                double ay = diry * forca;
                    p.velocidade_x += ax;
                    p.velocidade_y += ay;
                        if(distancia < raio_evento){
                            p.velocidade_x = 0;
                            p.velocidade_y = 0;
                            
                        }
   
        
    }
     public void desenhar(Graphics g){
         g.setColor(Color.BLACK);
         int tamanho =(int )(raio_vizual * 2);
         
         
            g.fillOval(
            (int)(x-raio_vizual),
                    (int)(y - raio_vizual),
                    tamanho,
                    tamanho
            );
        
    }
    
    
}
