package org.example;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Mythread5 extends Thread{
    value v1;
    Mythread5(value v1){
        this.v1=v1;
    }
    @Override
    public void run() {
        for (int i=0;i<1000;i++){
            v1.increment();
        }
    }
}
class value{
    int count=0;
    Lock lock=new ReentrantLock(); //manual working according to us we manage
    //one time only one can access
     void increment(){
         lock.lock();
         //best practice
         //it is auto locking by jvm synchronized (this) {}
         try {
             count++;
         }
         finally {
             lock.unlock();
         }

    }

}
public class Syncronizeex {
    public static void main(String[] args) throws InterruptedException {
        value v=new value();
        Mythread5 t1=new Mythread5(v);
        Mythread5 t2=new Mythread5(v);
        t1.start();;
        t2.start();
        t1.join();
        t2.join();
        System.out.println(v.count);
    }

}
