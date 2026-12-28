package org.example;

public class Student {
    static int studentCount;
   Student(){
       studentCount++;
   }
   static void showTotalStudents(){
       System.out.println(studentCount);
   }

    public static void main(String[] args) {
       Student s1=new Student();
        Student s2=new Student();
        Student s3=new Student();
        Student s4=new Student();
        Student s5=new Student();
        Student.showTotalStudents();






    }
}
