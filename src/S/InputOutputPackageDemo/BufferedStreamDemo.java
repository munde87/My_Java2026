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


import java.io.*;

public class BufferedStreamDemo {
    public static void main(String args[]) {
        try {
            FileOutputStream fout = new FileOutputStream("C:\\Java_rep\\Project\\BufferTest.txt");
            BufferedOutputStream bout = new BufferedOutputStream(fout);
            String s = "Buffered Stream Example in Java.";
            byte b[] = s.getBytes();
            bout.write(b);
            bout.flush();
            bout.close();
            fout.close();
            System.out.println("Write success...");

            FileInputStream fin = new FileInputStream("C:\\Java_rep\\Project\\BufferTest.txt");
            BufferedInputStream bin = new BufferedInputStream(fin);
            int i;
            while ((i = bin.read()) != -1) {
                System.out.print((char) i);
            }
            bin.close();
            fin.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
