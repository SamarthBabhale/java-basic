package org.example;
class Mythread3 extends Thread{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        System.out.println("running.....");
    }
}
public class Test {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        Mythread3 t1=new Mythread3();
        t1.start();
        //t1.start(); telling like create again another thread on same task and that task already running
        //one thread object can be start only once
        Mythread3 t2=new Mythread3();
        t2.start();//this is possible bec different thread creating

    }
}
