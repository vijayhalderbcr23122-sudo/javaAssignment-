import java.sql.*;

public class JDBCInsert {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "password");
            PreparedStatement ps = con.prepareStatement("INSERT INTO students VALUES (?, ?, ?)");
            ps.setInt(1, 1);
            ps.setString(2, "Vijay");
            ps.setInt(3, 5);
            int i = ps.executeUpdate();
            if (i > 0) {
                System.out.println("Connection Successful");
                System.out.println("Record Inserted");
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}