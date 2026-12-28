package org.example;

public class interthreadcommunication {
    public static void main(String[] args) throws InterruptedException {
        threadwal t1=new threadwal();
        t1.start();
        System.out.println("main calling wait()");
        synchronized (t1){
            t1.wait();
        }
        System.out.println("main thread got notification");
    }
}
class threadwal extends  Thread{
    int total=0;

    @Override
    public void run() {
        synchronized (this){
            System.out.println("start calculation");
            for(int i=0;i<100;i++){
                total++;
            }
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("child thread giving notification");
            this.notify();

        }
    }
}
