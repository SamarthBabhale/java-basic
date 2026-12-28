package org.example;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Emailservice implements Runnable{
    void mail(){
        System.out.println("Email done");
    }

    @Override
    public void run() {
        mail();
    }
}
//this is the pool of threads
public class ExecutorFramework {
    public static void main(String[] args) {
        ExecutorService executorService= Executors.newFixedThreadPool(3);
        Emailservice e1=new Emailservice();
        Emailservice e2=new Emailservice();
        Emailservice e3=new Emailservice();
        Emailservice e4=new Emailservice();
        Emailservice e5=new Emailservice();
        for(int i=1;i<=6;i++){
            int taskNum=i;
            executorService.submit(e1);
            executorService.submit(e2);
            executorService.submit(e3);
            executorService.submit(e4);
            executorService.submit(e5);
            executorService.shutdown();

        }
    }
}
