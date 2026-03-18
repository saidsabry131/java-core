package org.example;

import java.sql.*;

public class Example3 {
    public static void main(String[] args) {
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root","root"))
        {
            String sql = "Select * from product";
            PreparedStatement stmt = con.prepareStatement(sql);

            ResultSet st = stmt.executeQuery();
//            boolean st2 = stmt.execute();
//            System.out.println(st2);
            // the pointer start from above the first row
            while(st.next())
            {
                System.out.println(st.getInt(1) + "  "+st.getString(2)+"   "+ st.getInt(3));
            }
        } catch (SQLException e ) {
            e.printStackTrace();
        }
    }
}
