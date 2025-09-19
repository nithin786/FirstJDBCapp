package com.telusko.jdbclearning;
import java.sql.*;

public class LaunchApp4 {
    public static void main(String[] args) throws ClassNotFoundException, SQLException
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url ="jdbc:mysql://localhost:3306/jdbclearning";
        String user ="root";
        String password= "Mansha@786";
        Connection connect = DriverManager.getConnection(url, user, password);
        Statement statement = connect.createStatement();

        String sql="DELETE FROM studentInfo WHERE id=8";
        int rowaffected =statement.executeUpdate(sql);
        if(rowaffected==0){
            System.out.println("unable to delete");
        }
        else{
            System.out.println("deleted successfully");
        }

        statement.close();
        connect.close();
    }
}
