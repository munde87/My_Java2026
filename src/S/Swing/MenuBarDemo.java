/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Swing;

/**
 *
 * @author Dell
 */
import javax.swing.*;

public class MenuBarDemo {
    JFrame frm;
    JMenuBar jmb;
    JMenu jm;
    JMenuItem i1, i2, i3, i4, i5;
    
    MenuBarDemo(){
        frm = new JFrame("MENU PAGE");
        
        jmb = new JMenuBar();
        
        jm = new JMenu("Menu");
        
        i1 = new JMenuItem("Cut");
        i2 = new JMenuItem("Copy");
        i3 = new JMenuItem("Paste");
        i4 = new JMenuItem("Rename");
        i5 = new JMenuItem("Select All");
        
        frm.setJMenuBar(jmb);
        jmb.add(jm);
        
        jm.add(i1);
        jm.add(i2);
        jm.add(i3);
        jm.add(i4);
        jm.add(i5);
        
        frm.setSize(500,500);
        frm.setLayout(null);
        frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frm.setVisible(true);
        
        
    }
    
    public static void main(String[] args){
        new MenuBarDemo();
    }
}


