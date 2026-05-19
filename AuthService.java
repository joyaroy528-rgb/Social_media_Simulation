import java.sql.*;

import java.util.Scanner;

public class AuthService extends BaseService {

    private static User currentUser = null;
    private static int attempt = 0;
    private static boolean isLocked = false;

    public static User getCurrentUser() {
        return currentUser;
    }

    public static boolean login() {

        if (isLocked) {
            System.out.println(" Account is LOCKED. System closed!");
            System.exit(0);
        }

        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DBConnection.getConnection();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Password: ");
            String pass = sc.nextLine();

            String sql = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));

                currentUser = user;
                attempt = 0;

                System.out.println("Login Success!");

                new AuthService().log("User logged in: ID " + user.getId());

                return true;

            } else {

                attempt++;
                System.out.println("Wrong Password Attempt: " + attempt);

                new AuthService().log("Failed login attempt: " + attempt);

                if (attempt >= 3) {
                    isLocked = true;

                    System.out.println(" Account Locked after 3 failed attempts!");
                    System.out.println("System Closing...");

                    new AuthService().log("Account locked due to 3 failed attempts");

                    System.exit(0);
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            new AuthService().log("Login error: " + e.getMessage());
        }

        return false;
    }

    public static void register() {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DBConnection.getConnection();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Password: ");
            String pass = sc.nextLine();

            String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, pass);

            ps.executeUpdate();

            System.out.println("User Registered!");

            new AuthService().log("New user registered: " + email);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            new AuthService().log("Register error: " + e.getMessage());
        }
    }

    public static void logout() {

        if (currentUser != null) {

            System.out.println("Logged Out Successfully!");

            new AuthService().log("User logged out: ID " + currentUser.getId());

            currentUser = null;

        } else {
            System.out.println("No user is currently logged in!");
        }
    }
}