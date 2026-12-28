package org.example.Staticcode.Dynamiccode;

import java.sql.*;
import java.util.Scanner;

public class InsertEx {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/courses";
        String username="root";
        String pass="Samarth@2005";
        Scanner sc=new Scanner(System.in);
        System.out.println("enter Id: ");
        int id=sc.nextInt();
        System.out.println("Enter name: ");
        String name=sc.nextLine();
        System.out.println("Enter Department: ");
        String dept=sc.nextLine();
        System.out.println("Enter salary: ");
        double salary=sc.nextDouble();
//        String sql= " INSERT INTO classA(Id,name,dept,salaray) VALUES("+id+",'"+name+"','"+dept+"',"+salary+");";
        try {
            Connection connection=DriverManager.getConnection(url,username,pass);
//            Statement statement=connection.createStatement();
//            int executeUpdate = statement.executeUpdate(sql);

            PreparedStatement preparedStatement=connection.prepareStatement("INSERT INTO classA(Id,name,dept,salaray) VALUES(?,?,?,?);");
            preparedStatement.setInt(1,id);
            preparedStatement.setString(2,name);
            preparedStatement.setString(3,dept);
            preparedStatement.setDouble(4,salary);
            preparedStatement.executeUpdate();
            System.out.println( " inserted");

        } catch (SQLException e) {
            e.getMessage();
        }


    }
}
