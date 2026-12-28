package org.example.Staticcode;

import java.sql.*;

public class ReadExample {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/courses";
        String username="root";
        String pass="Samarth@2005";
        String sql="SELECT * FROM classA";
        try {
            Connection connection = DriverManager.getConnection(url, username, pass);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()){
                int id=resultSet.getInt("Id");
                String name=resultSet.getString("name");
                String dept=resultSet.getString("dept");
                double sal=resultSet.getDouble("salaray");
                System.out.println("Id: "+id+" Name: "+name+" dept:"+dept+" Salary: "+sal);
            }
        } catch (SQLException e) {
            e.getMessage();
        }



    }
}
