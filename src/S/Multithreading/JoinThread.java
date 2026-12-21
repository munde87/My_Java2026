/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Multithreading;

/**
 *
 * @author Dell
 */

class A extends Thread {
    public void run(){
        System.out.println(Thread.currentThread().getName()+"start");
        for(int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getName()+"i: "+i);
            try{
                Thread.sleep(500);
            }catch(InterruptedException ex){
                
            }
        }
        System.out.println(Thread.currentThread().getName()+"is terminated");
    }
}

class B extends Thread {
    public void run(){
        System.out.println(Thread.currentThread().getName()+"start");
        for(int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getName()+"i: "+i);
            try{
                Thread.sleep(500);
            }catch(InterruptedException ex){
                
            }
        }
        System.out.println(Thread.currentThread().getName()+"is terminated");
    }
}

class C extends Thread {
    public void run(){
        System.out.println(Thread.currentThread().getName()+"start");
        for(int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getName()+"i: "+i);
            try{
                Thread.sleep(500);
            }catch(InterruptedException ex){
                
            }
        }
        System.out.println(Thread.currentThread().getName()+"is terminated");
    }
}
public class JoinThread {
    public static void main(String[] args){
        A t1 = new A();
         B t2 = new B();
          C t3 = new C();
          
          t1.setName("A ");
           t2.setName("B ");
            t3.setName("C ");
            
            t1.start();
            try{
                t1.join();
            } catch(Exception ex){
                
            }
            t2.start();
            t3.start();
    }
}
