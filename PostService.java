
import java.sql.*;


import java.util.Scanner;

public class PostService {

    static Scanner sc = new Scanner(System.in);

    
    public static void createPost(int userId) {

        System.out.print("Write Post: ");
        String content = sc.nextLine();

        createPost(userId, content);
    }


    public static void createPost(int userId, String content) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "INSERT INTO posts(user_id, content, likes) VALUES(?, ?, 0)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, content);

            ps.executeUpdate();

            System.out.println("Post Created!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    public static void viewPosts() {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT * FROM posts ORDER BY id ASC";

            ResultSet rs = con.createStatement().executeQuery(sql);

            System.out.println("\n===== ALL POSTS =====");

            while (rs.next()) {

                int postId = rs.getInt("id");

                Post p = new Post(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getString("content"),
                    rs.getInt("likes")
                );

                System.out.println("\nPost ID: " + p.id);

                System.out.println(
                    "Content: " + p.content
                );

                System.out.println(
                    "Likes: " + p.likes
                );

                
                CommentService.viewComments(postId);

                System.out.println("----------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    
    public static void likePost() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Post ID: ");

            int id =
                Integer.parseInt(sc.nextLine());

            String sql =
                "UPDATE posts SET likes = likes + 1 WHERE id=?";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setInt(1, id);

            int row = ps.executeUpdate();

            if (row > 0) {
                System.out.println("Liked!");
            } else {
                System.out.println("Post Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

