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
import java.io.FileInputStream;

public class FileInputStreamDemo {
    public static void main(String args[]) {
        try {
            FileInputStream fin = new FileInputStream("C:\\Java_rep\\Project\\B.txt");
            int i = 0;
            while ((i = fin.read()) != -1) {
                System.out.print((char) i);
            }
            fin.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}