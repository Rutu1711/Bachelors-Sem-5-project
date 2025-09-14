import java.sql.*;

public class connection {
    Connection c;
    Statement s;
    
    connection () {
        
        try {
            Class.forName("com.mysql.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost/CourseManagementSystem","root","rutu@1711");
            s = c.createStatement();
            System.out.println("Database Connected");
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
