package org.example.Exceptionhandling;
//Unchecked Exception
public class Invalidvalue extends RuntimeException  {
    public Invalidvalue(String message) {
        super(message);
    }
}
