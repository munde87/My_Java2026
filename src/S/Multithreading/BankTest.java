/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Multithreading;

/**
 *
 * @author Dell
 * 
 * 
 */

class Bank extends Thread{
    double bal = 5000;
    double amt = 0;

    Bank(double amt) {
        this.amt = amt;
    }
    
    public void run(){
        if(amt<=bal){
            System.out.println(Thread.currentThread().getName()+" Withdraw money");
            bal = bal - amt;
        }
        else{
            System.out.println("Innsufficient balance");
        }
    }
}
public class BankTest {
    public static void main(String[] args){
        Bank b1 = new Bank(5000);
        Thread t1 = new Thread(b1);
        Thread t2 = new Thread(b1);
        t1.setName("Alex");
        t2.setName("Joy");
        t1.start();
        t2.start(); 
    }
}

//corrupted data hai iss code me dono thread ko withdraw ho raha hai
/* output
Alex Withdraw money
Joy Withdraw money
*/
