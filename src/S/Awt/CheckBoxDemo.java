
package S.Awt;

/**
 *
 * @author Dell
 */
import java.awt.*;
import java.awt.event.*;


public class CheckBoxDemo extends WindowAdapter implements ItemListener{
    Frame frm;
    Label lblh, lbl1, lbl2, lbl3, lbl4;
    Checkbox ch1;
    Checkbox ch2;
    Checkbox ch3;
    Checkbox ch4;

    @Override
    public void windowClosing(WindowEvent e) {
        frm.dispose();
    }
    
    
    CheckBoxDemo(){
        frm = new Frame("CheckBox");
        
        lblh = new Label("CheckBox for Languages");
        lblh.setBounds(40, 40, 350, 25);
        
        lbl1 = new Label();
        lbl1.setBounds(40, 200, 100, 25);
        
        ch1 = new Checkbox("Java");
        ch1.setBounds(40, 75, 100, 25);

        ch2 = new Checkbox("Python");
        ch2.setBounds(40, 110, 100, 25);

        ch3 = new Checkbox("CPP");
        ch3.setBounds(40, 145, 100, 25);

        ch4 = new Checkbox("C");
        ch4.setBounds(40, 180, 100, 25);
        
      frm.add(lblh);
      frm.add(ch1);
      frm.add(ch2);
      frm.add(ch3);
      frm.add(ch4);
      
      frm.addWindowListener(this);
      
        ch1.addItemListener(this);
        ch2.addItemListener(this);
        ch3.addItemListener(this);
        ch4.addItemListener(this);
      
      frm.setSize(500, 500);
      frm.setLayout(null);
      frm.setVisible(true);
      
      
      
    }
    
    public static void main(String[] args){
        new CheckBoxDemo();
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if(ch1.getState()){
            lbl1.setText(ch1.getLabel()+ "Is checked");
        } else{
            lbl1.setText(ch1.getLabel()+ "Is unchecked");
        }
        
        if(ch2.getState()){
            lbl2.setText(ch2.getLabel()+ "Is checked");
        } else{
            lbl2.setText(ch2.getLabel()+ "Is unchecked");
        }
                       
        if(ch3.getState()){
            lbl3.setText(ch3.getLabel()+ "Is checked");
        } else{
            lbl3.setText(ch3.getLabel()+ "Is unchecked");
        }
                
         if(ch4.getState()){
            lbl4.setText(ch4.getLabel()+ "Is checked");
        } else{
            lbl4.setText(ch4.getLabel()+ "Is unchecked");
        }
    }
}
