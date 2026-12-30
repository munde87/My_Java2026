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

import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Locale;
import javax.swing.*;

public class FirstGUI extends WindowAdapter {
    JFrame frm;
    JLabel lblh, lbl;
    JTextField txt;
    JButton btn, btn1;
    
    
    FirstGUI(){
    frm = new JFrame("First GUI");
    
    lblh = new JLabel("First Swing APP");
    lblh.setBounds(40, 40, 300, 50);
    lblh.setFont(new Font("Arial", Font.BOLD, 20));
    frm.add(lblh);
    
    lbl = new JLabel("Input");
    lbl.setBounds(80, 80, 60, 40);
    frm.add(lbl);
    
    txt = new JTextField();
    txt.setBounds(160, 80, 100, 40);
    frm.add(txt);
    
    ImageIcon icon = new ImageIcon("C:\\Java_rep\\Project\\image\\Image-icon.png");
    Image image = icon.getImage();
    Image image1 = image.getScaledInstance(25, 25, Image.SCALE_SMOOTH);
    
    
    btn = new JButton(new ImageIcon(image1));
    btn.setBounds(160, 160, 100, 40);
    frm.add(btn);
    
    btn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String str = txt.getText();
            txt.setText(str.toUpperCase());
        }
    });
    
    btn1 = new JButton(new ImageIcon(image1));
    btn1.setBounds(160, 240, 100, 40);
    frm.add(btn1);
    
    btn1.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String str = txt.getText();
            txt.setText(str.toLowerCase(Locale.ITALY));
        }
    });
 
    
    
    
    frm.setSize(600,600);
    frm.setLayout(null);
    frm.setVisible(true);
    
    
    frm.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    frm.addWindowListener(this);
    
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
    
    
    
    public static void main(String[] args){
        new FirstGUI();
    }
}
