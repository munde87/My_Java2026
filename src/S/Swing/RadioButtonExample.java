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
import java.awt.event.*;

public class RadioButtonExample extends WindowAdapter implements ActionListener {
    JFrame frm;
    JLabel lblh;
    JRadioButton rb1,rb2, rb3;    
    JButton btn; 
    
    RadioButtonExample(){
        
        frm = new JFrame("GENDER");
        
        lblh = new JLabel("CHOOSE YOUR GENDER");
        lblh.setBounds(50, 50, 300, 30);
        
        rb1 = new JRadioButton("Male");    
        rb1.setBounds(100, 100, 150, 30);      
    
        rb2 = new JRadioButton("Female");    
        rb2.setBounds(100, 150, 150, 30); 
        
        rb3 = new JRadioButton("Crossgender");    
        rb3.setBounds(100, 200, 150, 30); 
        
        ButtonGroup bg=new ButtonGroup();
        bg.add(rb1);
        bg.add(rb2);
        bg.add(rb3);
        
        btn = new JButton("CLICK");
        btn.setBounds(100, 310, 90, 40);
        
        frm.add(lblh);
        frm.add(rb1);
        frm.add(rb2);
        frm.add(rb3);
        frm.add(btn);
        
        frm.setSize(500, 500);
        frm.setLayout(null);
        frm.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frm.addWindowListener(this);
        frm.setVisible(true);
        btn.addActionListener(this);
        
    }
    
 
    
     @Override
    public void windowClosing(WindowEvent e) {
        int i = JOptionPane.showConfirmDialog(frm, "DO you want to exit(Yes/No)?");
        if(i == JOptionPane.YES_OPTION){
            frm.dispose();
        }
        else if(i == JOptionPane.NO_OPTION){
            
        }
        else{
            
        }
    }
     public static void main(String[] args) {
     new RadioButtonExample();
     }

    @Override
    public void actionPerformed(ActionEvent e) {
     if(rb1.isSelected()){    
    JOptionPane.showMessageDialog(frm,"You are Male.");    
    }    
    if(rb2.isSelected()){    
   JOptionPane.showMessageDialog(frm,"You are Female.");    
   } 
    if(rb3.isSelected()){    
   JOptionPane.showMessageDialog(frm,"You are crossgender.");    
   }
    }
}
