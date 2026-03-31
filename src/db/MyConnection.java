package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyConnection {
    
    public static Connection getConnection() {
        Connection con = null;
        try {
            // 1. Load the Driver (The JAR you added)
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            // 2. The Connection String
            // "school_db" is the name you created in the Command Line
            String url = "jdbc:mysql://localhost:3306/student_db";
            String user = "root"; // Your MySQL username
            String pass = "1234"; // Your MySQL password
            
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connection Successful!");
            
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e.getMessage());
        }
        return con;
    }
}                              
    