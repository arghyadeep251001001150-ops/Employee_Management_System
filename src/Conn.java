import java.sql.*;

public class Conn {

    Connection c;
    Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/?serverTimezone=UTC", "root", "123456789");
            s = c.createStatement();
            s.executeUpdate("CREATE DATABASE IF NOT EXISTS empolyeemanagementsystem");
            s.executeUpdate("USE empolyeemanagementsystem");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS employee (" +
                    "name VARCHAR(100), " +
                    "fname VARCHAR(100), " +
                    "dob VARCHAR(40), " +
                    "salary VARCHAR(20), " +
                    "address VARCHAR(255), " +
                    "phone VARCHAR(20), " +
                    "email VARCHAR(120), " +
                    "education VARCHAR(50), " +
                    "designation VARCHAR(80), " +
                    "aadhar VARCHAR(20), " +
                    "empid VARCHAR(20) PRIMARY KEY" +
                    ")");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
