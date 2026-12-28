package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Insertusingstatement {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/courses";
        String username="root";
        String pass="Samarth@2005";
        String sql = """
                INSERT INTO classA VALUES(7,'Soham','UPSC',80000)
                """;
        try {
            Connection Connection = DriverManager.getConnection(url, username, pass);//build connection
            Statement statement=Connection.createStatement();//Run static query use Statement
            statement.executeUpdate(sql); //for run query
            System.out.println("Data inserted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
