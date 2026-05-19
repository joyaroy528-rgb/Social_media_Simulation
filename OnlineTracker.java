import java.util.HashSet;

public class OnlineTracker {
    public static HashSet<Integer> onlineUsers = new HashSet<>();

    public static void login(int id) {
        onlineUsers.add(id);
    }

    public static void logout(int id) {
        onlineUsers.remove(id);
    }

    public static void show() {
        System.out.println("Online Users: " + onlineUsers);
    }
}