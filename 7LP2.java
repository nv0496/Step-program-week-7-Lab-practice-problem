class Post {
    String author;
    String content;
    String time;

    public Post(String author, String content, String time) {
        this.author = author;
        this.content = content;
        this.time = time;
    }

    public void display() {
        System.out.println("Author: " + author);
        System.out.println("Content: " + content);
        System.out.println("Time: " + time);
    }
}

class InstagramPost extends Post {
    int likes;
    String hashtags;

    public InstagramPost(String author, String content, String time, int likes, String hashtags) {
        super(author, content, time);
        this.likes = likes;
        this.hashtags = hashtags;
    }

    @Override
    public void display() {
        System.out.println("\n[Instagram Post]");
        System.out.println(author + ": " + content);
        System.out.println("Hashtags: " + hashtags);
        System.out.println("Likes: " + likes);
        System.out.println("Posted at: " + time);
    }
}

class TwitterPost extends Post {
    int retweets;

    public TwitterPost(String author, String content, String time, int retweets) {
        super(author, content, time);
        this.retweets = retweets;
    }

    @Override
    public void display() {
        System.out.println("\n[Twitter Post]");
        System.out.println(author + ": " + content);
        System.out.println("Characters: " + content.length());
        System.out.println("Retweets: " + retweets);
        System.out.println("Posted at: " + time);
    }
}

class LinkedInPost extends Post {
    int connections;

    public LinkedInPost(String author, String content, String time, int connections) {
        super(author, content, time);
        this.connections = connections;
    }

    @Override
    public void display() {
        System.out.println("\n[LinkedIn Post]");
        System.out.println("Author: " + author + " | Connections: " + connections);
        System.out.println("Content: " + content);
        System.out.println("Posted at: " + time);
    }
}

public class SocialMediaFeed {
    public static void main(String[] args) {
        Post insta = new InstagramPost("Alice", "Enjoying the sunset!", "10:30 PM", 120, "#sunset #chill");
        Post tweet = new TwitterPost("Bob", "Just finished my project!", "11:00 AM", 45);
        Post linkedin = new LinkedInPost("Charlie", "Excited to join a new role at XYZ Corp.", "9:00 AM", 500);

        insta.display();
        tweet.display();
        linkedin.display();
    }
}
