package org.example;

public class myThread4 extends Thread {
    @Override
    public void run() {
        for (int i=0;i<5;i++){
            System.out.println("Thread run: "+i);
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
