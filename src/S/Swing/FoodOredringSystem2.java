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


import java.awt.*;
import java.awt.event.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Random; // 1. Added Random import
import javax.swing.*;

public class FoodOredringSystem2 extends WindowAdapter implements ActionListener {

    JFrame frm;
    JPanel pnl;
    JLabel lblHeader, lblh, lblt;
    JCheckBox ch1, ch2, ch3, ch4, ch5, ch6;
    JButton btn, clear, print;
    JTextField txt;
    JTextArea billArea;

    String receipt = "";

    FoodOredringSystem2() {

        frm = new JFrame("FOOD ORDER SYSTEM");

        pnl = new JPanel();
        pnl.setBounds(0, 0, 950, 70);
        pnl.setBackground(Color.DARK_GRAY);
        pnl.setLayout(null);

        lblHeader = new JLabel("!! WELCOME TO FOOD PLAZA !!");
        lblHeader.setBounds(250, 15, 500, 40);
        lblHeader.setFont(new Font("Arial", Font.BOLD, 26));
        lblHeader.setForeground(Color.WHITE);
        pnl.add(lblHeader);

        lblh = new JLabel("ADD YOUR FOOD CHOICE:");
        lblh.setBounds(40, 90, 300, 30);
        lblh.setFont(new Font("Arial", Font.BOLD, 16));

        ch1 = new JCheckBox("Pizza @ 200");
        ch1.setBounds(40, 130, 160, 30);

        ch2 = new JCheckBox("Burger @ 100");
        ch2.setBounds(220, 130, 160, 30);

        ch3 = new JCheckBox("Coffee @ 30");
        ch3.setBounds(40, 170, 160, 30);

        ch4 = new JCheckBox("Tea @ 10");
        ch4.setBounds(220, 170, 160, 30);

        ch5 = new JCheckBox("Samosa @ 50");
        ch5.setBounds(40, 210, 160, 30);

        ch6 = new JCheckBox("Noodles @ 120");
        ch6.setBounds(220, 210, 160, 30);

        btn = new JButton("ORDER");
        btn.setBounds(140, 260, 100, 40);
        btn.addActionListener(this);

        lblt = new JLabel("TOTAL BILL:");
        lblt.setBounds(40, 320, 100, 30);
        lblt.setFont(new Font("Arial", Font.BOLD, 14));

        txt = new JTextField();
        txt.setBounds(140, 320, 150, 30);
        txt.setEditable(false);

        clear = new JButton("CLEAR");
        clear.setBounds(50, 370, 120, 40);
        clear.addActionListener(this);

        print = new JButton("PRINT");
        print.setBounds(200, 370, 120, 40);
        print.addActionListener(this);

        billArea = new JTextArea();
        billArea.setBounds(420, 90, 480, 350);
        billArea.setEditable(false);
        billArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        frm.add(pnl);
        frm.add(lblh);
        frm.add(ch1);
        frm.add(ch2);
        frm.add(ch3);
        frm.add(ch4);
        frm.add(ch5);
        frm.add(ch6);
        frm.add(btn);
        frm.add(lblt);
        frm.add(txt);
        frm.add(clear);
        frm.add(print);
        frm.add(billArea);

        frm.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frm.addWindowListener(this);

        frm.setSize(950, 520);
        frm.setLayout(null);
        frm.setVisible(true);
    }

    int getQuantity(String food) {
        String input = JOptionPane.showInputDialog(frm, "Enter quantity of " + food);
        if (input == null || input.trim().isEmpty()) {
            return -1;
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frm, "Please enter a valid number!");
            return -1;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btn) {

            int amount = 0;
            int qty;
            int srNo = 1;

            Calendar cal = Calendar.getInstance();
            DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
            String todayDate = formatter.format(cal.getTime());

            Random rand = new Random();
            int billNo = 100000 + rand.nextInt(900000);

            receipt = "\t\t !! SHRI !!\n";
            receipt += "----------------------------------------------------------\n";
            receipt += " Date: " + todayDate + "\t\t\tBillNo: " + billNo + "\n";
            receipt += "----------------------------------------------------------\n";
            receipt += " SrNo.\tItem\t\tRate\tQty\tTotal\n";
            receipt += "----------------------------------------------------------\n";

            if (ch1.isSelected()) {
                qty = getQuantity("Pizza");
                if (qty == -1) return;
                int total = 200 * qty;
                amount += total;
                receipt += " " + (srNo++) + "\tPizza\t\t200\t" + qty + "\t" + total + "\n";
            }

            if (ch2.isSelected()) {
                qty = getQuantity("Burger");
                if (qty == -1) return;
                int total = 100 * qty;
                amount += total;
                receipt += " " + (srNo++) + "\tBurger\t\t100\t" + qty + "\t" + total + "\n";
            }

            if (ch3.isSelected()) {
                qty = getQuantity("Coffee");
                if (qty == -1) return;
                int total = 30 * qty;
                amount += total;
                receipt += " " + (srNo++) + "\tCoffee\t\t30\t" + qty + "\t" + total + "\n";
            }

            if (ch4.isSelected()) {
                qty = getQuantity("Tea");
                if (qty == -1) return;
                int total = 10 * qty;
                amount += total;
                receipt += " " + (srNo++) + "\tTea\t\t10\t" + qty + "\t" + total + "\n";
            }

            if (ch5.isSelected()) {
                qty = getQuantity("Samosa");
                if (qty == -1) return;
                int total = 50 * qty;
                amount += total;
                receipt += " " + (srNo++) + "\tSamosa\t\t50\t" + qty + "\t" + total + "\n";
            }

            if (ch6.isSelected()) {
                qty = getQuantity("Noodles");
                if (qty == -1) return;
                int total = 120 * qty;
                amount += total;
                receipt += " " + (srNo++) + "\tNoodles\t\t120\t" + qty + "\t" + total + "\n";
            }

            if (amount == 0) {
                JOptionPane.showMessageDialog(frm, "Please select food first!");
                receipt = "";
                billArea.setText("");
            } else {
                receipt += "----------------------------------------------------------\n";
                receipt += "\t\t\tGrand Total: Rs. " + amount;
                txt.setText("Rs. " + amount);
                billArea.setText(receipt);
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
            billArea.setText("");
            receipt = "";
        }

        if (e.getSource() == print) {
            if (billArea.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(frm, "Please order food first!");
            } else {
                try {
                    billArea.print();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frm, "Printing Error: " + ex.getMessage());
                }
            }
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        int i = JOptionPane.showConfirmDialog(frm, "Do you want to exit ?", "Exit Confirmation", JOptionPane.YES_NO_CANCEL_OPTION);
        if (i == JOptionPane.YES_OPTION) {
            frm.dispose();
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new FoodOredringSystem2();
    }
}
