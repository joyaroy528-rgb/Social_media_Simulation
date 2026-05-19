
public class Post {
    int id;
    int userId;
    String content;
    int likes;

    
    public Post(int id, int userId, String content, int likes) {
        this.id = id;
        this.userId = userId;
        this.content = content;
        this.likes = likes;
    }

    public void show() {
        System.out.println(content);
    }

    public void show(String prefix) {
        System.out.println(prefix + content);
    }
}