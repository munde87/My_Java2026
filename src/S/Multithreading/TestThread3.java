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
class UserThread3 implements Runnable{

    @Override
    public void run() {
       System.out.println("Thread : "+Thread.currentThread().getName()+ " Starts");
       for(int i=1; i<=5; i++){
           System.out.println(Thread.currentThread().getName()+" i: "+i);
           try{
               Thread.sleep(1000);
           }catch(InterruptedException ex){
               
           }
       }
        System.out.println(Thread.currentThread().getName()+ " Terminated");
    }
   
    
}
public class TestThread3 {
           public static void main(String[] args){
        UserThread3 ut = new UserThread3();
        UserThread3 ut2 = new UserThread3();
        Thread t1 = new Thread(ut);
        Thread t2 = new Thread(ut2);
        
        t1.setName("Thread A");
        t2.setName("Thread B");
        t1.start();
        t2.start();
    }
}
