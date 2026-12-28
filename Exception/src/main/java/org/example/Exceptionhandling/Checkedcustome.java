package org.example.Exceptionhandling;

import java.util.Scanner;

public class Checkedcustome {
    public static void main(String[] args) {
            service s=new service();
            //try-catch required
        try {
            s.order(1);

        } catch (Invalidvalue e) {
            System.out.println(e.getMessage());
        }

    }
}
