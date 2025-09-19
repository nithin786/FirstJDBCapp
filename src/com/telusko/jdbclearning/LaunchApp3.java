package com.telusko.jdbclearning;
import java.sql.*;

public class LaunchApp3 {
    public static void main(String[] args) throws ClassNotFoundException, SQLException
    {
        Class.forName("com.mysql.cj.jdbc.Driver");


        String url ="jdbc:mysql://localhost:3306/jdbclearning";
        String user ="root";
        String password= "Mansha@786";
        Connection connect = DriverManager.getConnection(url, user, password);
        Statement statement = connect.createStatement();

        String sql="SELECT * FROM studentInfo";
        ResultSet rs =statement.executeQuery(sql);
        while(rs.next()){
            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getString(4));
        }
        rs.close();
        statement.close();
        connect.close();
    }
}
