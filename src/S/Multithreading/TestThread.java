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

class UserThread extends Thread{

    @Override
    public void run() {
       System.out.println("Thread : "+getName()+ " Starts");
       for(int i=1; i<=5; i++){
           System.out.println(getName()+" i: "+i);
           try{
               Thread.sleep(1000);
           }catch(InterruptedException ex){
               
           }
       }
        System.out.println(getName()+ " Terminated");
    }
   
    
}
public class TestThread {
    public static void main(String[] args){
        UserThread ut = new UserThread();
        ut.setName("Thread A");
        ut.start();
    }
}
