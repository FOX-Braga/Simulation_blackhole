/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lib;
import java.awt.Color;
import java.awt.Graphics;
import lib.*;
import lib.black_hole;

/**
 *
 * @author sadbo
 */
public class particula_lux {
    double x;
    double y;
    double velocidade_x;
    double velocidade_y;
    double raio = 1;
    
    
    

public particula_lux(double x,double y,double velocidade_x,double velocidade_y,double raio ){


    this .x = x;
    this .y = y;
    this .velocidade_x = velocidade_x;
    this .velocidade_y = velocidade_y;
    this .raio = raio;

}

public void mover (){
    x = x + velocidade_x;
    y = y + velocidade_y;
}
public void desenhar(Graphics g, black_hole bh){
    double dx = bh.x - this.x;
        double dy = bh.y - this.y;
        double dist = Math.sqrt(dx * dx + dy * dy);
    
    g.setColor(Color.WHITE);
    g.fillRect((int)x, (int)y, 1,1);
    if (dist < 60) g.setColor(Color.WHITE);
    else if (dist < 90) g.setColor(Color.YELLOW);
    else if (dist < 130) g.setColor(Color.ORANGE);
    else g.setColor(new Color(150, 0, 0)); // Vermelho escuro

    g.fillOval((int)x, (int)y, 3, 3);
}
}