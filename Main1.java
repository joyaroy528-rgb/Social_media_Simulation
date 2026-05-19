import java.util.Scanner;

public class Main1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n================================");
            System.out.println("      SOCIAL MEDIA APP");
            System.out.println("================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.println("================================");

            System.out.print("Enter Choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input!");
                continue;
            }

            switch (choice) {

                case 1:
                    AuthService.register();
                    break;

                case 2:

                    if (AuthService.login()) {

                        User user = AuthService.getCurrentUser();

                        if (user == null) {
                            System.out.println("Login failed!");
                            break;
                        }

                        int userId = user.getId();

                        OnlineTracker.login(userId);

                        boolean running = true;

                        while (running) {

                            System.out.println("\n---------- DASHBOARD ----------");
                            System.out.println("1. Create Post");
                            System.out.println("2. View Posts");
                            System.out.println("3. Like Post");
                            System.out.println("4. Comment Post");
                            System.out.println("5. Friend Request");
                            System.out.println("6. View Friend Requests");
                            System.out.println("7. Accept Friend Request");
                            System.out.println("8. Reject Friend Request");
                            System.out.println("9. Show Online Users");
                            System.out.println("10. View Friends");
                            System.out.println("11. Unfriend");
                            System.out.println("12. Logout");
                            System.out.println("--------------------------------");

                            System.out.print("Enter Choice: ");

                            int c;

                            try {
                                c = Integer.parseInt(sc.nextLine());
                            } catch (Exception e) {
                                System.out.println("Invalid input!");
                                continue;
                            }

                            switch (c) {

                                case 1:
                                    PostService.createPost(userId);
                                    break;

                                case 2:
                                    PostService.viewPosts();
                                    break;

                                case 3:
                                    PostService.likePost();
                                    break;

                                case 4:
                                    CommentService.addComment(userId);
                                    break;

                                case 5:
                                    FriendService.sendRequest(userId);
                                    break;

                                case 6:
                                    FriendService.viewRequests(userId);
                                    break;

                                case 7:
                                    FriendService.acceptRequest();
                                    break;

                                case 8:
                                    FriendService.rejectRequest();
                                    break;

                                case 9:
                                    OnlineTracker.show();
                                    break;

                                case 10:
                                    FriendService.viewFriends(userId);
                                    break;

                                case 11:
                                    FriendService.unfriend(userId);
                                    break;

                                case 12:
                                    OnlineTracker.logout(userId);
                                    AuthService.logout();
                                    running = false;
                                    break;

                                default:
                                    System.out.println("Invalid Choice!");
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.println("System Closed!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}