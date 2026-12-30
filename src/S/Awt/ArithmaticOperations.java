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

public class ArithmaticOperations extends WindowAdapter{
    Frame frm;
    Label lblh, lbl1, lbl2;
    TextField txt, txt1, txtr;
    Button addbtn, subbtn, mulbtn, divbtn;

    @Override
    public void windowClosing(WindowEvent e) {
       frm.dispose();
    }
    
    
    
    ArithmaticOperations(){
        frm = new Frame("CALCULATOR");
        
        lblh = new Label("ARITHMATIC CALCULATOR");
        lblh.setBounds(40, 40, 160, 40);
        
        lbl1 = new Label("NUM 1");
        lbl1.setBounds(60, 80, 100, 30);
        
        
    }
    
    
}
