package com.telusko.jdbclearning;
import java.sql.*;

public class LaunchApp5 {
    public static void main(String[] args) throws ClassNotFoundException, SQLException
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url ="jdbc:mysql://localhost:3306/jdbclearning";
        String user ="root";
        String password= "Mansha@786";


        Connection connect = DriverManager.getConnection(url, user, password);


        Statement statement = connect.createStatement();

        String sql="UPDATE studentInfo SET sage=24 WHERE id=1";
        boolean status =statement.execute(sql);
        if(status){
            System.out.println("if statement");
            ResultSet rs =statement.getResultSet();
            while(rs.next()){
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getString(4));
            }
            rs.close();
        }
        else{
            System.out.println("else statement");
            int rowaffected =statement.getUpdateCount();
            if(rowaffected==0){
                System.out.println("no rows affected");
            }
            else{
                System.out.println(rowaffected+" rows affected");
            }
        }
        statement.close();
        connect.close();
    }
}
