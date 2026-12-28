package org.example.Understanding;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connectionex {
    private static final String url="jdbc:mysql://localhost:3306/corses";
    private static final String username="root";
    private static final String password="Samarth@2005";

    public static void main(String[] args) {
       try {
           Class.forName("com.mysql.cj.jdbc.Driver");//loading driver
           Connection connection= DriverManager.getConnection(url,username,password);
           System.out.println("Database connected");
           connection.close(); //close connection

       } catch (Exception e) {
           System.out.printf("Mysql driver not found");
           e.printStackTrace();
       }

    }
}
