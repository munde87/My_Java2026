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

class D extends Thread {
    public void run(){
        System.out.println(Thread.currentThread().getPriority()+" start thread 1");
        for(int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getPriority()+"i: "+i);
            try{
                Thread.sleep(500);
            }catch(InterruptedException ex){
                
            }
        }
        System.out.println(Thread.currentThread().getPriority()+" is terminated");
    }
}

class E extends Thread {
    public void run(){
        System.out.println(Thread.currentThread().getPriority()+" start thread 2");
        for(int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getPriority()+"i: "+i);
            try{
                Thread.sleep(500);
            }catch(InterruptedException ex){
                
            }
        }
        System.out.println(Thread.currentThread().getPriority()+" is terminated");
    }
}

class F extends Thread {
    public void run(){
        System.out.println(Thread.currentThread().getPriority()+" start thread 3");
        for(int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getPriority()+"i: "+i);
            try{
                Thread.sleep(500);
            }catch(InterruptedException ex){
                
            }
        }
        System.out.println(Thread.currentThread().getPriority()+" is terminated");
    }
}

public class PriorityTest {
    public static void main(String[] args){
        D t1 = new D();
        E t2 = new E();
        F t3 = new F();
        
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t2.start();
        t3.start();
    }
}
