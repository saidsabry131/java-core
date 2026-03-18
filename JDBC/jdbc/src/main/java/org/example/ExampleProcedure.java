package org.example;

import com.mysql.cj.jdbc.MysqlDataSource;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class ExampleProcedure {
    public static void main(String[] args) {
        Properties props = new Properties();
        String msg = "world";
        String sql = "{call get_name(?,?)}";

        MysqlDataSource mysqlDS = new MysqlDataSource();
        try(FileInputStream fis = new FileInputStream("src/main/resources/app.properties")) {
            props.load(fis);
            mysqlDS.setURL(props.getProperty("url"));
            mysqlDS.setPassword(props.getProperty("password"));
            mysqlDS.setUser(props.getProperty("username"));
            Connection con = mysqlDS.getConnection();
//            con.setAutoCommit(false);
            
            if(con!=null)
            {
                CallableStatement myCall = con.prepareCall(sql);
                myCall.setInt(1,3);
                boolean x= myCall.execute();
                 myCall.registerOutParameter(2, Types.VARCHAR);
                 msg = myCall.getString(2);
//                ResultSet rs = myCall.getResultSet();

                System.out.println(msg);
//                while(rs.next())
//                {
//                    System.out.println(rs.getInt("id") + "  "+rs.getString("name")+"   "+ rs.getInt("price"));
//
//                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
