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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
/**
 *
 * @author ASUS
 */
public class CounterApp extends WindowAdapter implements ActionListener {
    
    Frame frm;
    TextField txt;
    Label lbl1;
    Label lbl2;
    Button btn;

    @Override
    public void windowClosing(WindowEvent e) {
        frm.dispose();
    }
    
    
    
    CounterApp(){
        frm = new Frame("Counter App");
        
        lbl1 = new Label("Total Words: ");
        lbl1.setBounds(50, 50, 200, 30);
        
        lbl2 = new Label ("Total Char: ");
        lbl2.setBounds(50, 90, 200, 30);
        
        txt = new TextField();
        txt.setBounds(50, 140, 200, 30);
        
        btn = new Button("Count");
        btn.setBounds(50, 190, 120, 40);
        
        frm.add(lbl1);
        frm.add(lbl2);
        frm.add(txt);
        frm.add(btn);
        
        frm.setSize(500,500);
        frm.setLayout(null);
        frm.setVisible(true);
        
        frm.addWindowListener(this);
        
        btn.addActionListener(this);
        
    }
    
    public static void main (String [] args){
        new CounterApp();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
        String str = txt.getText();
        
//        String word = str.trim();
        int Wcount = str.split("\\s").length;
        lbl1.setText("Total Words: "+Wcount);
        
        int Ccount = str.length();
        lbl2.setText("Total Char: "+Ccount);
        
        
        }catch(Exception ex){
            
        }
        
    }
    }
    
