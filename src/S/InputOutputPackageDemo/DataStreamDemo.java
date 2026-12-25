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

public class DataStreamDemo {
    public static void main(String args[]) {
        try {
            FileOutputStream fout = new FileOutputStream("C:\\Java_rep\\Project\\Data.bin");
            DataOutputStream dout = new DataOutputStream(fout);
            dout.writeInt(101);
            dout.writeDouble(95.50);
            dout.writeBoolean(true);
            dout.close();
            System.out.println("Data written...");

            FileInputStream fin = new FileInputStream("C:\\Java_rep\\Project\\Data.bin");
            DataInputStream din = new DataInputStream(fin);
            System.out.println("Int: " + din.readInt());
            System.out.println("Double: " + din.readDouble());
            System.out.println("Boolean: " + din.readBoolean());
            din.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
