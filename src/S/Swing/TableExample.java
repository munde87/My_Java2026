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
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class TableExample {
    JFrame frm;
    JTable jt;
    
    TableExample(){
        
        String data[][]={ {"101","Amit","670000"},    
                            {"102","Jai","780000"},    
                            {"101","Sachin","700000"}};    
        String column[]={"ID","NAME","SALARY"};  
        
        frm = new JFrame("TABLE");
        

        
        jt = new JTable(data,column);
        

        
        JScrollPane jsp = new JScrollPane(jt);
        jsp.setBounds(40, 40, 400, 400);
        jt.setCellSelectionEnabled(true);
        ListSelectionModel select = jt.getSelectionModel();
        select.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        select.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                String Data = null;
                
                int[] row = jt.getSelectedRows();
                int[] column = jt.getSelectedColumns();
                
                for(int i=0; i<row.length; i++){
                    for(int j=0; j<column.length; j++){
                      Data = (String) jt.getValueAt(row[i], column[j]); 
                    }
                }
                System.out.println("Table element selected is: " + Data);
            }
        });
        

        
        frm.add(jsp);
       //frm.add(jt);
        
        frm.setSize(500,500);
        frm.setLayout(null);
        frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frm.setVisible(true);
        
        
        
    }
    
    public static void main(String[] args){
        new TableExample();
    }
}
