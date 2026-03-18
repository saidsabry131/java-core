package org.example;

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("starting .... ");
        try(Connection con = DriverManager.getConnection("jdbc:mysql://mysql_db:3306/jdbc_db", "root", "root"))
        {
            String sql = "insert into  product values (600,'lap',50000)";
            Statement stmt = con.createStatement();

            int rs = stmt.executeUpdate(sql);

            System.out.println("rs : "+rs);
//            if(rs!=null) {
////                while (rs.next()) {
////                    System.out.println(rs.getInt("id") + "  " + rs.getString("name") + "  " + rs.getInt("price"));
////                }
//            }else{
//                System.out.println("null rs");
//            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}