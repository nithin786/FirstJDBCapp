package com.telusko.jdbclearning;
import java.sql.*;
import java.util.Scanner;

public class LaunchApp6 {
    public static void main(String[] args) {
        Connection connect =null;
        Statement statement;
        PreparedStatement pstmnt=null;
        try {
            connect = jdbcUtil.getConnection();


            String query ="INSERT INTO studentInfo(id,sname,sage,scity) VALUES (?,?,?,?)";
            pstmnt = connect.prepareStatement(query);


            System.out.println("please enter the details");
            Scanner sc =new Scanner(System.in);
            System.out.println("enter id");
            Integer id =sc.nextInt();

            System.out.println("enter name");
            String name =sc.next();

            System.out.println("enter age");
            Integer age =sc.nextInt();

            System.out.println("enter city");
            String city =sc.next();
            pstmnt.setInt(1,id);
            pstmnt.setString(2,name);
            pstmnt.setInt(3,age);
            pstmnt.setString(4,city);



            int rowAffected =pstmnt.executeUpdate();
            if(rowAffected==0){
                System.out.println("unable to insert");
            }
            else{
                System.out.println("inserted successfully");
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
