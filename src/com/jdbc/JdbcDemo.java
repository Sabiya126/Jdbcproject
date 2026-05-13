package com.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
public class JdbcDemo {
    public static void main(String[] args) {
        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");
            // Create Statement
            Statement st = con.createStatement();
            // Insert Data
            st.executeUpdate("insert into student values(3,'baba',22)");
            // Select Data
            ResultSet rs = st.executeQuery("select * from student");
            // Display Data
            while(rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getInt("age")
                );
            }
            con.close();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}