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

public class FoodOrderSystem extends WindowAdapter implements ActionListener {
    JFrame frm;
    JLabel lblh;
    JCheckBox ch1, ch2, ch3, ch4;
    JButton btn;

    FoodOrderSystem() {
        frm = new JFrame("FOOD ORDER SYSTEM");

        lblh = new JLabel("ADD YOUR FOOD CHOICE");
        lblh.setBounds(50, 50, 300, 30);
        

        ch1 = new JCheckBox("Pizza @ 100");
        ch1.setBounds(100, 100, 150, 30);

        ch2 = new JCheckBox("Burger @ 80");
        ch2.setBounds(100, 150, 150, 30);

        ch3 = new JCheckBox("Sandwich @ 90");
        ch3.setBounds(100, 200, 150, 30);

        ch4 = new JCheckBox("Tea @ 10");
        ch4.setBounds(100, 250, 150, 30);

        btn = new JButton("ORDER");
        btn.setBounds(100, 310, 90, 40);
        btn.addActionListener(this);

        frm.add(lblh);
        frm.add(ch1);
        frm.add(ch2);
        frm.add(ch3);
        frm.add(ch4);
        frm.add(btn);

        frm.setSize(500, 500);
        frm.setLayout(null);
        frm.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frm.addWindowListener(this);
        frm.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        float amount = 0;
        String msg = "";

        if (ch1.isSelected()) {
            amount += 100;
            msg += "Pizza: 100\n";
        }
        if (ch2.isSelected()) {
            amount += 80;
            msg += "Burger: 80\n";
        }
        if (ch3.isSelected()) {
            amount += 90;
            msg += "Sandwich: 90\n";
        }
        if (ch4.isSelected()) {
            amount += 10;
            msg += "Tea: 10\n";
        }
        

        msg += "-----------------\n";
        JOptionPane.showMessageDialog(frm, msg + "Total: " + amount);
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
        new FoodOrderSystem();
    }
}

