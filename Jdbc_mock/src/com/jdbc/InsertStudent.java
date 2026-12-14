
package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mockdb";
        String username = "root";
        String password = "2005";

        try  {
        	
        	Scanner sc = new Scanner(System.in);

            System.out.println("Enter ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Name:");
            String name = sc.nextLine();

            System.out.println("Enter Email:");
            String email = sc.nextLine();

            String sql = "insert into mockdb1 (id,name,email) values (?,?,?)";

            Connection con = DriverManager.getConnection(url, username, password);
                 PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, email);

                ps.executeUpdate();

                System.out.println("Records inserted successfully");
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
