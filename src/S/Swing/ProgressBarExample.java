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

public class ProgressBarExample {
    JFrame frm;
    JLabel lblh;
    JProgressBar jb;
    int i = 0;
    
    ProgressBarExample(){
        frm = new JFrame("PROGRESS BAR");
        
        lblh = new JLabel("PROGRESS");
        lblh.setBounds(30, 30, 100, 40);
        
        jb = new JProgressBar(0, 2000);
        jb.setBounds(60, 60, 100, 30);
        
        jb.setValue(0);
        jb.setStringPainted(true);
        frm.add(lblh);
        frm.add(jb);
        
        frm.setSize(500,500);
        frm.setLayout(null);
         frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frm.setVisible(true);
         
    }
    
    public void iterate(){    
   while(i<=2000){    
    jb.setValue(i);    
    i=i+50;    
    try{Thread.sleep(150);}catch(Exception e){}    
} 
    }
   
   public static void main(String[] args){
       ProgressBarExample m = new ProgressBarExample();
       m.iterate();
   }
}
