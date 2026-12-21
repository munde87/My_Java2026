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
class Table{
    public synchronized void printTable(int n){
        for(int i = 1; i <=10; i++){
        System.out.println(n*i);
    
        try{
            Thread.sleep(1000);
        }catch(InterruptedException ex){
    }
        
        }
    }
}
    
    class Thread1 extends Thread{
        Table table;
        Thread1(Table table){
            this.table = table;
        }
        public void run(){
            table.printTable(11);
        }
    }
        class Thread2 extends Thread{
        Table table;
        Thread2(Table table){
            this.table = table;
        }
        public void run(){
            table.printTable(20);
        }
    }
    
public class MainThread {
    public static void main(String[] args){
        Table table = new Table();
        Thread1 t1 = new Thread1(table);
        Thread2 t2 = new Thread2(table);
        t1.start();
        t2.start();
    }
    
}

