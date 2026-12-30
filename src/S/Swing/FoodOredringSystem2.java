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

public class FoodOredringSystem2 implements ActionListener {

    JFrame frm;
    JLabel lblh, lblt;

    JCheckBox ch1, ch2, ch3, ch4, ch5, ch6;

    JButton btn, clear, print;
    JTextField txt;

    String receipt = "";

    FoodOredringSystem2() {

        frm = new JFrame("FOOD ORDER SYSTEM");

        lblh = new JLabel("ADD YOUR FOOD CHOICE");
        lblh.setBounds(50, 50, 300, 30);

        ch1 = new JCheckBox("Pizza @ 200");
        ch1.setBounds(50, 80, 150, 30);

        ch2 = new JCheckBox("Burger @ 100");
        ch2.setBounds(250, 80, 150, 30);

        ch3 = new JCheckBox("Coffee @ 30");
        ch3.setBounds(50, 130, 150, 30);

        ch4 = new JCheckBox("Tea @ 10");
        ch4.setBounds(250, 130, 150, 30);

        ch5 = new JCheckBox("Samosa @ 50");
        ch5.setBounds(50, 180, 150, 30);

        ch6 = new JCheckBox("Noodles @ 120");
        ch6.setBounds(250, 180, 150, 30);

        btn = new JButton("ORDER");
        btn.setBounds(150, 250, 100, 40);
        btn.addActionListener(this);

        clear = new JButton("CLEAR");
        clear.setBounds(70, 370, 120, 40);
        clear.addActionListener(this);

        print = new JButton("PRINT");
        print.setBounds(220, 370, 120, 40);
        print.addActionListener(this);

        lblt = new JLabel("TOTAL BILL:");
        lblt.setBounds(50, 310, 100, 30);

        txt = new JTextField();
        txt.setBounds(150, 310, 150, 30);
        txt.setEditable(false);

        frm.add(lblh);

        frm.add(ch1);
        frm.add(ch2);
        frm.add(ch3);
        frm.add(ch4);
        frm.add(ch5);
        frm.add(ch6);

        frm.add(btn);
        frm.add(clear);
        frm.add(print);

        frm.add(lblt);
        frm.add(txt);

        frm.setSize(500, 500);
        frm.setLayout(null);

        frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frm.setVisible(true);
    }

    
    int getQuantity(String food) {

        String input = JOptionPane.showInputDialog(
                frm, "Enter quantity of " + food);

        if (input == null) {
            return -1;
        }

        return Integer.parseInt(input);
    }

    // Button events
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btn) {

            int amount = 0;
            int qty;
            receipt = "        FOOD BILL\n";
            receipt += "--------------------------\n";

            if (ch1.isSelected()) {

                qty = getQuantity("Pizza");
                if (qty == -1) return;

                amount += 200 * qty;
                receipt += "Pizza x " + qty + " = " + (200 * qty) + "\n";
            }

            if (ch2.isSelected()) {

                qty = getQuantity("Burger");
                if (qty == -1) return;

                amount += 100 * qty;
                receipt += "Burger x " + qty + " = " + (100 * qty) + "\n";
            }

            if (ch3.isSelected()) {

                qty = getQuantity("Coffee");
                if (qty == -1) return;

                amount += 30 * qty;
                receipt += "Coffee x " + qty + " = " + (30 * qty) + "\n";
            }

            if (ch4.isSelected()) {

                qty = getQuantity("Tea");
                if (qty == -1) return;

                amount += 10 * qty;
                receipt += "Tea x " + qty + " = " + (10 * qty) + "\n";
            }

            if (ch5.isSelected()) {

                qty = getQuantity("Samosa");
                if (qty == -1) return;

                amount += 50 * qty;
                receipt += "Samosa x " + qty + " = " + (50 * qty) + "\n";
            }

            if (ch6.isSelected()) {

                qty = getQuantity("Noodles");
                if (qty == -1) return;

                amount += 120 * qty;
                receipt += "Noodles x " + qty + " = " + (120 * qty) + "\n";
            }

            if (amount == 0) {

                JOptionPane.showMessageDialog(frm,
                        "Please select food first!");

                receipt = "";

            } else {

                receipt += "--------------------------\n";
                receipt += "Total Bill = Rs. " + amount;

                txt.setText("Rs. " + amount);
            }
        }

        
        if (e.getSource() == clear) {

            ch1.setSelected(false);
            ch2.setSelected(false);
            ch3.setSelected(false);
            ch4.setSelected(false);
            ch5.setSelected(false);
            ch6.setSelected(false);

            txt.setText("");
            receipt = "";
        }

        
        if (e.getSource() == print) {

            if (receipt.equals("")) {

                JOptionPane.showMessageDialog(frm,
                        "Please order food first!");

            } else {

                JOptionPane.showMessageDialog(frm,
                        receipt,
                        "FOOD BILL",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {

        new FoodOredringSystem2();
    }
}

