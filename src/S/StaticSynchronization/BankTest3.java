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
class Customer{      
 int amount=10000;      
 
 synchronized void withdraw(int amount){      
  System.out.println("going to withdraw the amount of: "+amount);      
      
  if(this.amount<amount){      
    System.out.println("Innsufficient balance: waiting for deposit...");      
    try{wait();}catch(Exception e){}      
  }      
  this.amount-=amount;      
  System.out.println("withdraw completed, Thank You!");      
 }      

 synchronized void deposit(int amount){      
  System.out.println("going to deposit the amount of: "+amount);      
  this.amount+=amount;      
  System.out.println("deposit completed, Thank You! ");      
  notify();      
 }      
}      

     
public class BankTest3 {
     public static void main(String args[]){      
  final Customer c=new Customer();      
  new Thread(){      
    public void run(){c.withdraw(15000);}      
  }.start();      
  new Thread(){      
    public void run(){c.deposit(10000);}      
  }.start();      
 } 
}
