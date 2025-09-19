package com.telusko.jdbclearning;
import java.sql.*;
import java.util.Scanner;

public class LaunchBatch {
    public static void main(String[] args) {
        Connection connect =null;
        PreparedStatement pstmnt=null;
        ResultSet rs=null;
        try {
            connect = jdbcUtil.getConnection();

            String sql="UPDATE studentInfo SET sage=? WHERE id=?";
            pstmnt=connect.prepareStatement(sql);
            pstmnt.setInt(1,10);
            pstmnt.setInt(2,1);
            pstmnt.addBatch();
            pstmnt.setInt(1,20);
            pstmnt.setInt(2,2);
            pstmnt.addBatch();
            pstmnt.setInt(1,30);
            pstmnt.setInt(2,3);
            pstmnt.addBatch();
            pstmnt.executeBatch();
            System.out.println("done");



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
