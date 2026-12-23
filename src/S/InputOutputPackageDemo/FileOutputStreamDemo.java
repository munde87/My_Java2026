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

public class FileOutputStreamDemo {
    public static void main(String[] args){
        try{
            FileOutputStream fout = new FileOutputStream("C:\\Java_rep\\Project\\A.txt");
            fout.write(65);
            fout.close();
            System.out.println("Sucess");
        }catch(Exception ex){
            System.out.println("Ex: "+ex);
        }
    }
}
