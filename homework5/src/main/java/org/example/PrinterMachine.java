package org.example;

public class PrinterMachine implements printable,scannable{

    @Override
    public void print() {
        System.out.println("print here");
    }

    @Override
    public void scan() {
        System.out.println("scan here");

    }

    public static void main(String[] args) {
        PrinterMachine p=new PrinterMachine();
        p.print();
        p.scan();
    }
}
