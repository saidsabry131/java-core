package org.example;

import com.mysql.cj.jdbc.MysqlDataSource;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class Example5_DataSource {
    public static void main(String[] args) {
        Properties props = new Properties();

        MysqlDataSource mysqlDS = new MysqlDataSource();
        try(FileInputStream fis = new FileInputStream("src/main/resources/app.properties")) {
            props.load(fis);
            mysqlDS.setURL(props.getProperty("url"));
            mysqlDS.setPassword(props.getProperty("password"));
            mysqlDS.setUser(props.getProperty("username"));

            String sql = "delete from product where name =?";
            if(mysqlDS.getConnection()!=null)
            {
                Connection con = mysqlDS.getConnection();
                PreparedStatement stmt = con.prepareStatement(sql);

                stmt.setString(1,"laptop");
                var rs1 = stmt.execute();
                System.out.println("rs1 : "+rs1); //
                var rs = stmt.getResultSet();
                while(rs.next())
                {
                    System.out.println(rs.getInt("id") + "  "+rs.getString("name")+"   "+ rs.getInt("price"));

                }
            }
        } catch (IOException | SQLException e) {
            e.printStackTrace();
        }
    }
}
