
import java.util.*;

class User {
    String name;
    HashSet<String> followers = new HashSet<>();

    User(String name) {
        this.name = name;
    }
}

class Post {
    String username, message;
    HashSet<String> likes = new HashSet<>();

    Post(String username, String message) {
        this.username = username;
        this.message = message;
    }
}

public class SocialMediaNetwork {

    static ArrayList<Post> posts = new ArrayList<>();
    static HashMap<String, User> users = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- SOCIAL MEDIA NETWORK ---");
            System.out.println("1. Register User");
            System.out.println("2. Follow User");
            System.out.println("3. Create Post");
            System.out.println("4. Like Post");
            System.out.println("5. View Posts");
            System.out.println("6. View Users");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter username: ");
                    String name = sc.nextLine();

                    if (users.containsKey(name)) {
                        System.out.println("User already exists!");
                    } else {
                        users.put(name, new User(name));
                        System.out.println("User registered!");
                    }
                    break;

                case 2:
                    System.out.print("Your username: ");
                    String a = sc.nextLine();
                    System.out.print("Follow username: ");
                    String b = sc.nextLine();

                    if (users.containsKey(a) &&
                        users.containsKey(b) && !a.equals(b)) {
                        users.get(b).followers.add(a);
                        System.out.println("Followed successfully!");
                    } else {
                        System.out.println("Invalid users!");
                    }
                    break;

                case 3:
                    System.out.print("Username: ");
                    String u = sc.nextLine();

                    if (users.containsKey(u)) {
                        System.out.print("Enter post: ");
                        String msg = sc.nextLine();
                        posts.add(new Post(u, msg));
                        System.out.println("Post created!");
                    } else {
                        System.out.println("User not found!");
                    }
                    break;

                case 4:
                    System.out.print("Username: ");
                    String liker = sc.nextLine();

                    System.out.print("Post number: ");
                    int index = sc.nextInt();
                    sc.nextLine();

                    if (users.containsKey(liker) &&
                        index > 0 && index <= posts.size()) {
                        posts.get(index - 1).likes.add(liker);
                        System.out.println("Post liked!");
                    } else {
                        System.out.println("Invalid input!");
                    }
                    break;

                case 5:
                    for (int i = 0; i < posts.size(); i++) {
                        Post p = posts.get(i);
                        System.out.println("\nPost " + (i + 1));
                        System.out.println(p.username + ": " + p.message);
                        System.out.println("Likes: " + p.likes.size());
                    }
                    break;

                case 6:
                    for (User user : users.values()) {
                        System.out.println(user.name +
                            " | Followers: " + user.followers.size());
                    }
                    break;

                case 7:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
