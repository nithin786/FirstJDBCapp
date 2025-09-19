package com.telusko.jdbclearning;
import java.sql.*;
import java.util.Scanner;

public class LaunchApp8 {
    public static void main(String[] args) {
        Connection connect =null;
        PreparedStatement pstmnt=null;
        try {
            connect = jdbcUtil.getConnection();
            String query ="DELETE FROM studentInfo WHERE id=?";
            pstmnt = connect.prepareStatement(query);
            System.out.println("please enter the details");
            Scanner sc =new Scanner(System.in);
            System.out.println("enter id");
            Integer id =sc.nextInt();
            pstmnt.setInt(1,id);
            int rowAffected =pstmnt.executeUpdate();
            if(rowAffected==0){
                System.out.println("unable to delete");
            }
            else{
                System.out.println("deleted successfully");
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
