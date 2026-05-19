import java.sql.*;

import java.util.Scanner;

public class FriendService {

    static Scanner sc = new Scanner(System.in);

    
    public static void sendRequest(int userId) {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Friend ID: ");
            int fid = Integer.parseInt(sc.nextLine());

            if (fid == userId) {
                System.out.println("You cannot add yourself!");
                return;
            }

            String check =
                "SELECT * FROM friends WHERE user_id=? AND friend_id=? AND status='pending'";

            PreparedStatement cps = con.prepareStatement(check);
            cps.setInt(1, userId);
            cps.setInt(2, fid);

            ResultSet crs = cps.executeQuery();

            if (crs.next()) {
                System.out.println("Request already sent!");
                return;
            }

            String sql =
                "INSERT INTO friends(user_id, friend_id, status) VALUES(?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, fid);
            ps.setString(3, "pending");

            ps.executeUpdate();

            System.out.println("Friend Request Sent!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

   
    public static void viewRequests(int userId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT * FROM friends WHERE friend_id=? AND status='pending'";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Friend Requests ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                
                Friend f = new Friend();
                f.setId(rs.getInt("id"));
                f.setUserId(rs.getInt("user_id"));
                f.setFriendId(rs.getInt("friend_id"));
                f.setStatus(rs.getString("status"));

                System.out.println(
                    "Request ID: " + f.getId() +
                    " | From User: " + f.getUserId()
                );
            }

            if (!found) {
                System.out.println("No friend requests");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    public static void acceptRequest() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Request ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql =
                "UPDATE friends SET status='accepted' WHERE id=? AND status='pending'";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int row = ps.executeUpdate();

            if (row > 0) {
                System.out.println("Friend Request Accepted!");
            } else {
                System.out.println("Invalid or already processed request!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    public static void rejectRequest() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Request ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql =
                "UPDATE friends SET status='rejected' WHERE id=? AND status='pending'";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int row = ps.executeUpdate();

            if (row > 0) {
                System.out.println("Friend Request Rejected!");
            } else {
                System.out.println("Invalid or already processed request!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    public static void viewFriends(int userId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT u.id, u.name FROM users u " +
                "JOIN friends f ON " +
                "((f.user_id = ? AND f.friend_id = u.id) OR " +
                "(f.friend_id = ? AND f.user_id = u.id)) " +
                "WHERE f.status='accepted'";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, userId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== MY FRIENDS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                    rs.getInt("id") +
                    " | " +
                    rs.getString("name")
                );
            }

            if (!found) {
                System.out.println("No friends yet");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    public static void unfriend(int userId) {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Friend ID: ");
            int fid = Integer.parseInt(sc.nextLine());

            String sql =
                "DELETE FROM friends WHERE " +
                "((user_id=? AND friend_id=?) OR (user_id=? AND friend_id=?)) " +
                "AND status='accepted'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, fid);
            ps.setInt(3, fid);
            ps.setInt(4, userId);

            int row = ps.executeUpdate();

            if (row > 0) {
                System.out.println("Unfriended Successfully!");
            } else {
                System.out.println("Friend not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}