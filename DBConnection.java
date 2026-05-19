import java.sql.*;


public class DBConnection {

    
    private static Connection con = null;

    
    private DBConnection() {
    }

    
    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {

                
                Class.forName("com.mysql.cj.jdbc.Driver");

                
                con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/fake_social",
                        "root",
                        "joyaroy400"
                );

                System.out.println("Database Connected Successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Driver Not Found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General Error: " + e.getMessage());
        }

        return con;
    }

    
    public static void closeConnection() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
                System.out.println("Database Connection Closed!");
            }
        } catch (SQLException e) {
            System.out.println("Close Error: " + e.getMessage());
        }
    }
}