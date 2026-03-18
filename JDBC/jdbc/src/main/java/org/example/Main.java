package org.example;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root","root"))
        {
            System.out.println("enter name 11 : ");
            String p = new Scanner(System.in).nextLine();
            String sql = "select * from product where name = '" +p +"'" ;
//            String sql = "insert into product(id,name,price) value(3,'phone',300)";
            Statement stmt = con.createStatement();
//            stmt.execute(sql);
//            stmt.executeUpdate(sql);
           ResultSet st =  stmt.executeQuery(sql);

            while(st.next())
            {
                System.out.println(st.getInt(1)+"   "+st.getString(2)+"  " +st.getInt(3)+"  ");
            }

            System.out.println("Done):");






        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}