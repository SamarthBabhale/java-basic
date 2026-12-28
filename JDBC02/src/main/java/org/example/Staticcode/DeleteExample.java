package org.example.Staticcode;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteExample {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/courses";
        String username="root";
        String pass="Samarth@2005";
        String sql="DELETE FROM ClassA WHERE Id=2";
        try{
            Connection connection= DriverManager.getConnection(url,username,pass);
            Statement statement=connection.createStatement();
            statement.executeUpdate(sql);
            System.out.println("Value deleted");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
