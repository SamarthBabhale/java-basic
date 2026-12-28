package org.example.Exceptionhandling;

public class server {
    void error(int ee) throws Invaliderror {
        if(ee!=200){
            throw new Invaliderror("Not a User Problem");
        }
        System.out.println("User error");

    }
}
