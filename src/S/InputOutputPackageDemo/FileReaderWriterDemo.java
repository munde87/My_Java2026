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

public class FileReaderWriterDemo {
    public static void main(String args[]) {
        try {
            FileWriter fw = new FileWriter("C:\\Java_rep\\Project\\CharTest.txt");
            fw.write("Welcome to FileWriter in Java.");
            fw.close();
            System.out.println("Write success...");

            FileReader fr = new FileReader("C:\\Java_rep\\Project\\CharTest.txt");
            int i;
            while ((i = fr.read()) != -1) {
                System.out.print((char) i);
            }
            fr.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
