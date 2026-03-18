package org.example;

import java.sql.*;
import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root","root"))
        {
            System.out.println("enter name");
            String p = new Scanner(System.in).nextLine();
            String sql = "select * from product where name = ?" ;
//            String sql = "insert into product(id,name,price) value(3,'phone',300)";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1,p);
//            stmt.execute(sql);
//            stmt.executeUpdate(sql);
           ResultSet st =  stmt.executeQuery();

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