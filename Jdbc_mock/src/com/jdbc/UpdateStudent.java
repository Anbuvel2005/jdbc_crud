
package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mockdb";
        String username = "root";
        String password = "2005";

        try {

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Name:");
            String name = sc.nextLine();

            String sql = "UPDATE mockdb1 SET name=? WHERE id=?";

            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, id);

             ps.executeUpdate();
             
             System.out.println("Record Updated succesfully");

           

            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
