package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteStudent {

	public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mockdb";
        String username = "root";
        String password = "2005";

        try  {
        	
        	Scanner sc = new Scanner(System.in);

            System.out.println("Enter ID:");
            int id = sc.nextInt();
           

            

            String sql = "delete from  mockdb1 where id = (?)";

            Connection con = DriverManager.getConnection(url, username, password);
                 PreparedStatement ps = con.prepareStatement(sql);
                 
                 ps.setInt(1, id);
                 
                 ps.executeUpdate();
                 
                 System.out.println("record deleted successfully");


	}
        catch(Exception e) {
        	e.printStackTrace();
        }

}
}
