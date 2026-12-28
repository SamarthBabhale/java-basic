package org.example.Exceptionhandling;

public class trycatch {
    public static void main(String[] args) {
        try {
            int result=10/0;
        } catch (ArithmeticException e) {
            System.err.println("Invalid division");

        }
        finally {
            System.out.println("completed");
        }
    }
}
