package School_Managment_System;
import java.sql.*;

public class Conectionclass  {
    public static void main(String[] args) {
        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to Database
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db",
                "root",
                "dikshant@1410" // put your actual password
            );

            System.out.println("✅ Database Connected Successfully!");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
