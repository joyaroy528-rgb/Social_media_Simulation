import java.sql.*;

import java.util.Scanner;

public class CommentService {

    static Scanner sc = new Scanner(System.in);

    
    public static void addComment(int userId) {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Post ID: ");
            int postId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Comment: ");
            String comment = sc.nextLine();

            String sql =
                "INSERT INTO comments(post_id, user_id, comment) VALUES(?, ?, ?)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setInt(1, postId);
            ps.setInt(2, userId);
            ps.setString(3, comment);

            int row = ps.executeUpdate();

            if (row > 0) {
                System.out.println("Comment Added!");
            } else {
                System.out.println("Comment Failed!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    public static void viewComments(int postId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT * FROM comments WHERE post_id=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setInt(1, postId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("----- Comments -----");

            while (rs.next()) {

                found = true;

                System.out.println(
                    "User " +
                    rs.getInt("user_id") +
                    ": " +
                    rs.getString("comment")
                );
            }

            if (!found) {
                System.out.println("No Comments");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

   
    public static void viewAllComments() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM comments";

            ResultSet rs =
                con.createStatement().executeQuery(sql);

            System.out.println("\n--- ALL COMMENTS ---");

            while (rs.next()) {

                System.out.println(
                    "Post ID: " +
                    rs.getInt("post_id") +
                    " | User ID: " +
                    rs.getInt("user_id") +
                    " | Comment: " +
                    rs.getString("comment")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}