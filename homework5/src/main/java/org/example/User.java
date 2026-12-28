package org.example;

abstract public class User {
    String name;
    User(String name){
        this.name=name;
    }
    void showName(){
        System.out.println(name);
    }
     public static class Studenta extends User{
        String course="java";
         Studenta(String name){
             super(name);
         }
         void showStudentDetails(){
             System.out.println("name "+name);
             System.out.println("course "+course);
         }
    }

    public static void main(String[] args) {
        Studenta s=new Studenta("Arav");
        s.showStudentDetails();
    }
}

