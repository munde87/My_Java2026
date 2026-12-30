/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Awt;

/**
 *
 * @author Dell
 */

import java.awt.*;
import java.awt.event.*;


public class AdditionGUI extends WindowAdapter implements ActionListener{
    Frame frm;
    Label lblh, lbl1, lbl2, lblr;
    TextField txt, txt1, txtr;
    Button btn;

    @Override
    public void windowClosing(WindowEvent e) {
        frm.dispose();
    }
    
    
    AdditionGUI(){
        frm = new Frame("Calculator");
       
         
        
        lblh = new Label("Addition of Numbers");
        lblh.setBounds(40, 40, 160, 60);
        lblh.setFont(new Font("Arial", Font.BOLD, 14));
        frm.add(lblh);
        
        lbl1 = new Label("NUM 1");
        lbl1.setBounds(80, 100, 100, 40);
        frm.add(lbl1);
        
        lbl2 = new Label("NUM 2");
        lbl2.setBounds(80, 160, 100, 40);
        frm.add(lbl2);
        
        lblr = new Label("RESULT");
        lblr.setBounds(80, 280, 100, 40);
        frm.add(lblr);
        
        txt = new TextField();
        txt.setBounds(180, 100, 100, 40);
        frm.add(txt);
        
        txt1 = new TextField();
        txt1.setBounds(180, 160, 100, 40);
        frm.add(txt1);
        
        txtr = new TextField();
        txtr.setBounds(180, 280, 100, 40);
        frm.add(txtr);
        
        btn = new Button("CALCULATE");
        btn.setBounds(180,220, 100, 40);
        frm.add(btn);
        
        
        
        frm.setSize(500, 500);
        frm.setLayout(null);
        frm.setVisible(true);
        
         frm.addWindowListener(this);
         btn.addActionListener(this);
        
    }
    
    public static void main(String[] args){
        new AdditionGUI();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int a = Integer.parseInt(txt.getText());
        int b = Integer.parseInt(txt1.getText());
        int sum = a+b;
        txtr.setText(String.valueOf(sum));
    }
    
    
}
