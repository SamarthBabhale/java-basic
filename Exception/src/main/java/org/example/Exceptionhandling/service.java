package org.example.Exceptionhandling;

public class service {
    void order(int id){
        if(id!=1){
            throw new Invalidvalue("value enter not valid");
        }
        System.out.println("Iphone 18 190000/-");
    }
}
