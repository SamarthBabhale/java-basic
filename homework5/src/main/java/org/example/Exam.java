package org.example;

public class Exam {
    final int MAX_MArk=100;
    void showMarks(){
        System.out.println(MAX_MArk);
    }

    public static void main(String[] args) {
        Exam e1=new Exam();

        e1.showMarks();
    }

}
