/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.StaticSynchronization;

/**
 *
 * @author Dell
 */
class Bank1 extends Thread{
    double bal = 5000;
    double amt = 0;

    Bank1(double amt) {
        this.amt = amt;
    }
    
    public void run(){
        synchronized(this){
        if(amt<=bal){
            System.out.println(Thread.currentThread().getName()+" Withdraw money");
            bal = bal - amt;
        }
        else{
            System.out.println("Innsufficient balance");
        }
    }
    }
}
public class BankTest1 {
        public static void main(String[] args){
        Bank1 b1 = new Bank1(5000);
        Bank1 b2 = new Bank1(5000);
        Thread t1 = new Thread(b1);
        Thread t2 = new Thread(b1);
        Thread t3 = new Thread(b2);
        Thread t4 = new Thread(b2);
        t1.setName("Alex");
        t2.setName("Joy");
        t3.setName("Rohit");
        t4.setName("Virat");
        t1.start();
        t2.start(); 
        t3.start();
        t4.start();
    }
}


//incorrupted data
