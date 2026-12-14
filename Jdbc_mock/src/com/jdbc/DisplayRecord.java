package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DisplayRecord {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mockdb";
        String username = "root";
        String password = "2005";

        try {

            String sql = "select * from  mockdb1";

            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet res = ps.executeQuery();

            while (res.next()) {

                System.out.println("ID: " + res.getInt("id"));
                System.out.println("Name: " + res.getString("name"));
                System.out.println("Email: " + res.getString("email"));

               
            }

           

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}