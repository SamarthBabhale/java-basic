package org.example.Staticcode;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateExample {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/courses";
        String username="root";
        String pass="Samarth@2005";
        String sql= """
                UPDATE classA SET name='hariya' WHERE Id=2;
                """;
        try{
            Connection connection= DriverManager.getConnection(url,username,pass);
            Statement statement=connection.createStatement();
            statement.executeUpdate(sql);
            System.out.println("Value updated");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
