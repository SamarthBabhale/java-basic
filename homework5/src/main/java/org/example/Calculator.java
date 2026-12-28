package org.example;

public class Calculator {
    static int add(int a,int b){
        return a+b;
    }
    static int subtract(int a,int b){
        return a-b;
    }
    static int multiply(int a,int b){
        return a*b;
    }
    static int divide(int a,int b){
        return a/b;
    }

    public static void main(String[] args) {
        System.out.println(Calculator.add(1,2));
        Calculator.subtract(3,4);
                Calculator.multiply(5,4);
                Calculator.divide(2,6);


    }
}
