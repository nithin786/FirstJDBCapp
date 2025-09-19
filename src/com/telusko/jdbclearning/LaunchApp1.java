package com.telusko.jdbclearning;
import java.sql.*;

public class LaunchApp1 {
    public static void main(String[] args) throws ClassNotFoundException, SQLException
    {
        Class.forName("com.mysql.cj.jdbc.Driver");


        String url ="jdbc:mysql://localhost:3306/jdbclearning";
        String user ="root";
        String password= "Mansha@786";
        Connection connect = DriverManager.getConnection(url, user, password);

        Statement statement = connect.createStatement();
        //connect.setAutoCommit(true); // before executing the query

        String sql="INSERT INTO studentInfo(id,sname,sage,scity) VALUES (3,'Lavanya',56,'Armoor')";
        int rowaffected =statement.executeUpdate(sql);
        if(rowaffected==0){
            System.out.println("unable to insert");
        }
        else{
            System.out.println("inserted successfully");
        }
        statement.close();
        connect.close();
    }
}
