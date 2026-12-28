package org.example;

public class WaysofCreatingObjectofString {
    public static void main(String[] args) {
        String s1="java";
        String s2=new String("java");
        //sop where store string literal that why hashcode same
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        String s3="java";
        System.out.println(s3.hashCode());

    }
}
