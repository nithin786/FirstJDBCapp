package com.telusko.jdbclearning;
import java.sql.*;
import java.util.Scanner;

public class LaunchApp7 {
    public static void main(String[] args) {
        Connection connect =null;
        PreparedStatement pstmnt=null;
        try {
            connect = jdbcUtil.getConnection();
            String query ="UPDATE studentInfo SET sage=? WHERE id=?";
            pstmnt = connect.prepareStatement(query);

            System.out.println("please enter the details");
            Scanner sc =new Scanner(System.in);
            System.out.println("enter id");
            Integer id =sc.nextInt();
            System.out.println("enter age");
            Integer age =sc.nextInt();
            pstmnt.setInt(1,age);
            pstmnt.setInt(2,id);
            int rowAffected =pstmnt.executeUpdate();
            if(rowAffected==0){
                System.out.println("unable to update");
            }
            else{
                System.out.println("updated successfully");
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
