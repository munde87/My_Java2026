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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;


public class NotePadMenu extends WindowAdapter {
     JFrame frm;
    JMenuBar jmb;
    JMenu file, edit, view;
    JMenuItem i1, i2, i3, i4, i5, e1, e2, e3, e4, e5, v1, v2;
    JTextArea txta;
    
    NotePadMenu(){
        frm = new JFrame("MENU PAGE");
        
        jmb = new JMenuBar();
        
        file = new JMenu("File");
        edit = new JMenu("Edit");
        view = new JMenu("View");
        
        i1 = new JMenuItem("New Tab");
        i2 = new JMenuItem("New File");
        i3 = new JMenuItem("New Window");
        i4 = new JMenuItem("Open");
        i5 = new JMenuItem("Save");
        
        e1 = new JMenuItem("Cut");
        e2 = new JMenuItem("Copy");
        e3 = new JMenuItem("Paste");
        e4 = new JMenuItem("Delete");
        e5 = new JMenuItem("SelectAll");
        
        v1 = new JMenuItem("Zoom In");
        v2 = new JMenuItem("Zoom Out");
        
        txta = new JTextArea();
        txta.setBounds(0, 0, 2000, 2000);
        
        
        
        
        frm.setJMenuBar(jmb);
        frm.add(txta);
        jmb.add(file);
        jmb.add(edit);
        jmb.add(view);
        
        file.add(i1);
        file.add(i2);
        file.add(i3);
        file.add(i4);
        file.add(i5);
        
        edit.add(e1);
        edit.add(e2);
        edit.add(e3);
        edit.add(e4);
        edit.add(e5);
        
        view.add(v1);
        view.add(v2);
        
        frm.setSize(2000,2000);
        frm.setLayout(null);
        frm.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frm.setVisible(true);
        frm.addWindowListener(this);
        
        
        e1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource() == e1)
                    txta.cut();
            }
        });
        
        e2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource() == e2)
                    txta.copy();
            }
        });
        
        e3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource() == e3)
                    txta.paste();
            }
        });
        
        e5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource() == e5)
                    txta.selectAll();
            }
        });
        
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
    
    
    
    public static void main(String[] args){
        new NotePadMenu();
    }
    
}
