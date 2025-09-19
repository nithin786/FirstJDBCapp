package com.telusko.jdbclearning;
import java.sql.*;
import java.util.Scanner;

public class LaunchApp9 {
    public static void main(String[] args) {
        Connection connect =null;
        PreparedStatement pstmnt=null;
        ResultSet rs=null;
        try {
            connect = jdbcUtil.getConnection();
            String query ="SELECT * FROM studentInfo WHERE id=?";
            pstmnt = connect.prepareStatement(query);
            Scanner sc =new Scanner(System.in);
            System.out.println("enter id");
            Integer id =sc.nextInt();
            pstmnt.setInt(1,id);
            rs =pstmnt.executeQuery();
            if(rs.next()){
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getString(4));
            }

        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally {
            try {
                jdbcUtil.closeConnection(connect,pstmnt);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
