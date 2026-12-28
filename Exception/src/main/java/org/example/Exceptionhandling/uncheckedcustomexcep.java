package org.example.Exceptionhandling;

public class uncheckedcustomexcep {
    public static void main(String[] args) throws Invaliderror {
        server s=new server();
        //no try catch required
        s.error(290);
    }
}
