/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.InputOutputPackageDemo;

/**
 *
 * @author Dell
 */
import java.io.FileOutputStream;
public class FileOutputStreamDemo2 {
        public static void main(String args[]){    
           try{    
             FileOutputStream fout=new FileOutputStream("C:\\Java_rep\\Project\\B.txt");    
             String s="Welcome to java World.";    
             byte b[]=s.getBytes();   
             fout.write(b);    
             fout.close();    
             System.out.println("success...");    
            }catch(Exception e){System.out.println(e);}    
      }  
}
