package org.example;

import java.sql.*;

public class Example4 {
    public static void main(String[] args) {
        String sql = "SElect * from product where price >=?";
        try(Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root","root"))
        {
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setInt(1,501);
            ResultSet rs = stmt.executeQuery();
            while(rs.next())
            {
                System.out.println(rs.getInt("id") + "  "+rs.getString("name")+"   "+ rs.getInt("price"));

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
