import java.util.Vector;

// Class 1: Post
class Post {
    private int id;
    private String content;
    private int likes;

    public Post(int id, String content) {
        this.id = id;
        this.content = content;
        this.likes = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public void addLike() {
        likes++;
    }

    public void displayPost() {
        System.out.println("Post ID: " + id);
        System.out.println("Content: " + content);
        System.out.println("Likes: " + likes);
    }
}

// Class 2: Profile
class Profile {
    private int id;
    private String name;
    private int followers;

    public Profile(int id, String name, int followers) {
        this.id = id;
        this.name = name;
        this.followers = followers;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getFollowers() {
        return followers;
    }

    public void setFollowers(int followers) {
        this.followers = followers;
    }

    public void displayProfile() {
        System.out.println("Profile ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Followers: " + followers);
    }
}

// Class 3: SocialNetwork
class SocialNetwork {
    private String networkName;
    private Vector<Post> posts;
    private Vector<Profile> profiles;

    public SocialNetwork(String networkName) {
        this.networkName = networkName;
        this.posts = new Vector<>();
        this.profiles = new Vector<>();
    }

    public String getNetworkName() {
        return networkName;
    }

    public void setNetworkName(String networkName) {
        this.networkName = networkName;
    }

    public void addPost(Post post) {
        posts.add(post);
    }

    public void addProfile(Profile profile) {
        profiles.add(profile);
    }

    public void displayPosts() {
        System.out.println("\n=== POSTS ===");

        for (Post post : posts) {
            post.displayPost();
            System.out.println();
        }
    }

    public void displayProfiles() {
        System.out.println("\n=== PROFILES ===");

        for (Profile profile : profiles) {
            profile.displayProfile();
            System.out.println();
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Create social network
        SocialNetwork network = new SocialNetwork("My Social Network");

        // Create profiles
        Profile profile1 = new Profile(1, "Tamerlan", 150);
        Profile profile2 = new Profile(2, "Temirlan", 200);

        // Create posts
        Post post1 = new Post(1, "Hello everyone!");
        Post post2 = new Post(2, "My first Java project!");

        // Add likes
        post1.addLike();
        post1.addLike();
        post2.addLike();

        // Add profiles and posts to network
        network.addProfile(profile1);
        network.addProfile(profile2);

        network.addPost(post1);
        network.addPost(post2);

        // Display network information
        System.out.println("=== SOCIAL MEDIA NETWORKING PLATFORM ===");
        System.out.println("Network: " + network.getNetworkName());

        network.displayProfiles();
        network.displayPosts();

        // Compare profiles
        System.out.println("=== PROFILE COMPARISON ===");

        if (profile1.getFollowers() > profile2.getFollowers()) {
            System.out.println(profile1.getName() + " has more followers.");
        } else if (profile2.getFollowers() > profile1.getFollowers()) {
            System.out.println(profile2.getName() + " has more followers.");
        } else {
            System.out.println("Both profiles have equal followers.");
        }
    }
}
