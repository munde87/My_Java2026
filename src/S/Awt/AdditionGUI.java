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


public class AdditionGUI extends WindowAdapter{
    Frame frm;
    Label lblh, lbl1, lbl2;
    TextField txt, txt1;
    Button btn;

    @Override
    public void windowClosing(WindowEvent e) {
        frm.dispose();
    }
    
    
    AdditionGUI(){
        frm = new Frame("Calculator");
         frm.addWindowListener(this);
         
        
        lblh = new Label("Addition of Numbers");
        lblh.setBounds(40, 40, 100, 60);
        lblh.setFont(new Font("Arial", Font.BOLD, 14));
        
        frm.add(lblh);
        
       
        
        
    }
    
    
}
