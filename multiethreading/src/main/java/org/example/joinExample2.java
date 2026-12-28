package org.example;

public class joinExample2 {
    public static void main(String[] args) throws InterruptedException {
        DownloadFile d1=new DownloadFile();
        d1.start();
        d1.interrupt();//when any problem occur we use
        d1.join();
        System.out.println("let me open a file....");

    }
}
