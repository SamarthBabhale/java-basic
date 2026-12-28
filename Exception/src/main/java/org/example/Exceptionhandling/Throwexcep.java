package org.example.Exceptionhandling;

import java.util.Scanner;

public class Throwexcep {
    public static void main(String[] args) {
        try {
            int res=10/0;

        } catch (Exception e) {
            throw new RuntimeException("exception occur");
        }
    }
}
