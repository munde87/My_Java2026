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

public class ArithmaticOperations extends WindowAdapter implements ActionListener{
    Frame frm;
    Label lblh, lbl1, lbl2;
    TextField txt, txt1, txtr;
    Button addbtn, subbtn, mulbtn, divbtn, modbtn;

    @Override
    public void windowClosing(WindowEvent e) {
       frm.dispose();
    }
    
    
    
    ArithmaticOperations(){
        frm = new Frame("CALCULATOR");
        
        lblh = new Label("ARITHMATIC CALCULATOR");
        lblh.setBounds(40, 40, 160, 40);
        
        lbl1 = new Label("NUM 1");
        lbl1.setBounds(60, 80, 80, 30);
        
        lbl2 = new Label("NUM 2");
        lbl2.setBounds(60, 120, 80, 30);
        
        txt = new TextField();
        txt.setBounds(140, 80, 100, 25);
       
        
        txt1 = new TextField();
        txt1.setBounds(140, 120, 100, 25);
        
        
        txtr = new TextField();
        txtr.setBounds(80, 180, 130, 30);
        txtr.setEnabled(false);
        
        addbtn = new Button("ADD");
        addbtn.setBounds(40, 240, 100, 20);
        
        subbtn = new Button("SUB");
        subbtn.setBounds(160, 240, 100, 20);
        
        mulbtn = new Button("MUL");
        mulbtn.setBounds(40, 280, 100, 20);
        
        divbtn = new Button("DIV");
        divbtn.setBounds(160, 280, 100, 20);
        
        modbtn = new Button("MOD");
        modbtn.setBounds(90, 320, 100, 20);
        
        frm.add(lblh);
        frm.add(lbl1);
        frm.add(lbl2);
        frm.add(txt);
        frm.add(txt1);
        frm.add(txtr);
        frm.add(addbtn);
        frm.add(subbtn);
        frm.add(mulbtn);
        frm.add(divbtn);
        frm.add(modbtn);
        
        
        frm.setSize(600,600);
        frm.setLayout(null);
        frm.setVisible(true);
        
        frm.addWindowListener(this);
        addbtn.addActionListener(this);
        subbtn.addActionListener(this);
        mulbtn.addActionListener(this);
        divbtn.addActionListener(this);
        modbtn.addActionListener(this);
        
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        double n1 = Integer.parseInt(txt.getText());
        double n2 = Integer.parseInt(txt1.getText());
        
        String action = e.getActionCommand();
        double res = 0.0;
        
        if(action.equalsIgnoreCase("Add"))
                res = n1 + n2;
            else if(action.equalsIgnoreCase("Sub"))
                res = n1 - n2;
            else if(action.equalsIgnoreCase("Mul"))
                res = n1 * n2;
            else if(action.equalsIgnoreCase("Div"))
                res = n1 / n2;
            else if(action.equalsIgnoreCase("Mod"))
                res = n1 % n2;
            else;
        
         txtr.setText(String.valueOf(res)); 


    }
    public static void main(String[] args){
        new ArithmaticOperations();
    }
    
}
