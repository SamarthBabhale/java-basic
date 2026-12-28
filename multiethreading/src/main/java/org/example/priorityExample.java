package org.example;
class Myrunnalbe implements Runnable{
    @Override
    public void run() {
        Thread thread=Thread.currentThread();
        System.out.println(thread.currentThread().getName()+" "+ thread.getPriority() );
    }
}
public class priorityExample {
    public static void main(String[] args) {
        Thread t1=new Thread(new Myrunnalbe(),"Thread-1");
        t1.start();//child thread of main thread
        Thread t2=new Thread(new Myrunnalbe(),"Thread-2");
        t2.start();//child thread of main thread
    }
}
