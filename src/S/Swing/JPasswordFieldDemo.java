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

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class JPasswordFieldDemo implements ActionListener {
    JFrame frm;
    JLabel lblh, lbl1, lbl2;
    JPanel jpl;
    JTextField txta;
    JPasswordField pwf;
    JButton btn;
    
    JPasswordFieldDemo(){
        frm = new JFrame("LOGIN SYSTEM");
        
        jpl = new JPanel();
        jpl.setBounds(0, 0, 500, 60);
        jpl.setBackground(Color.CYAN);
        
        lblh = new JLabel("PLEASE LOGIN....");
        lblh.setBounds(140, 15, 180, 40);
        lblh.setFont(new Font("Arial", Font.BOLD, 20));
        
        lbl1 = new JLabel("USERNAME");
        lbl1.setBounds(60, 80, 100, 25);
        lbl1.setForeground(Color.BLUE);
        
        lbl2 = new JLabel("PASSWORD");
        lbl2.setBounds(60, 120, 100, 25);
        lbl2.setForeground(Color.BLUE);
        
        txta = new JTextField();
        txta.setBounds(160, 80, 100, 25);
        
        pwf = new JPasswordField();
        pwf.setBounds(160, 120, 100, 25);
        
        btn = new JButton("LOGIN");
        btn.setBounds(160, 160, 100, 25);
        btn.setBackground(Color.ORANGE);
        btn.addActionListener(this);
        
        
        frm.add(lblh);
        frm.add(jpl);
        frm.add(lbl1);
        frm.add(lbl2);
        frm.add(txta);
        frm.add(pwf);
        frm.add(btn);
        
        
        frm.setSize(500,500);
        frm.setLayout(null);
        frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frm.setVisible(true);
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String str = new String(pwf.getPassword());
        if(txta.getText().equals("admin") && str    .equals("admin123") ){
            JOptionPane.showMessageDialog(frm, "LOGIN SUCESSFUL");
        }
        else{
            JOptionPane.showMessageDialog(frm, "LOGIN FAILED");
        }
    }
    
    public static void main(String[] args){
        new JPasswordFieldDemo();
    }
}
