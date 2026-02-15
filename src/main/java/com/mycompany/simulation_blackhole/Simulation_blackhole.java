
package com.mycompany.simulation_blackhole;


import java.awt.*;
import javax.swing.*;
import lib.*;
import lib.universo;


public class Simulation_blackhole {

    public static void main(String[] args) {
            JFrame janela = new JFrame();
            universo uni = new universo();
         /**   JPanel universo = new JPanel();
            universo.setBackground(Color.BLACK);**/
                janela.setSize(800,600);
                janela.setTitle("Minha simulação");
                janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                janela.setVisible(true);
                janela.add(uni);
                
    
    
    }
}
