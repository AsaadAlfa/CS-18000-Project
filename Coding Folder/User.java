import java.util.ArrayList;

public class User implements UserInterface {

    private String username;
    private String password;
    private final ArrayList<Post> posts; // this is user's posts.
    private final ArrayList<String> friends; // these are usernames of people that I have followed...
    // ...They are the only people whose posts I see.
    private boolean canMakePost; // a user is able to post unless admin needs to take the permission away
    private ArrayList<Post> hiddenPosts;
    private ArrayList<String> blockedUsers; // usernames of users that I have blocked from friending me.
    private ArrayList<Post> visiblePosts; // the posts a user can see (posts made by their friends minus hidden posts)

    /*
    This is used to create a new user. Requires username and password, and initially has no posts or friends.
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.posts = new ArrayList<Post>();
        this.friends = new ArrayList<String>();
        this.canMakePost = true;
    }

    // getters and setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public ArrayList<Post> getPosts() {
        return posts;
    }

    @Override
    public ArrayList<String> getFriends() {
        return friends;
    }

    public ArrayList<String> getBlockedUsers() {
        return blockedUsers;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isCanMakePost() {
        return canMakePost;
    }

    public void setCanMakePost(boolean canMakePost) {
        this.canMakePost = canMakePost;
    }

    // other methods
    public Post makePost(String post) {
        if (canMakePost) {
            Post newPost = new Post(post);
            posts.add(newPost);
            return newPost;

        } else {
            System.out.println("You don't have permission to make posts.");
        }
        return null;
    }

    public void deletePost(Post post) {
        posts.remove(post);
    }

    public Comment commentOnPost(Post post, String message) {
        if (canMakePost) {
            Comment newComment = new Comment(this.username, message);
            post.addComment(newComment);
            return newComment;
        }
        return null;
    }

    public void upvote(Post post) {
        post.upvote(this.username);
    }

    public void upvote(Comment comment) {
        comment.upvote(this.username);
    }

    public void downvote(Post post) {
        post.downvote(this.username);
    }

    public void downvote(Comment comment) {
        comment.downvote(this.username);
    }

    public void hidePost(Post post) {
        post.addHiddenUser(this.username);
    }

    public void blockUser(String username) {
        blockedUsers.add(username);
    }

    public void addFriend(String username) {
        User friendObj = Database.searchUser(username);
        try {
            ArrayList<String> blockedNames = friendObj.getBlockedUsers();
            if (blockedNames == null) {
                this.friends.add(username);
                return;

            }
            for (String blockedName : blockedNames) {
                if (blockedName.equals(this.username)) {
                    System.out.println("You can't follow this user!");
                    return;
                }
            }
            this.friends.add(username);
        } catch (Exception e) {
            //e.printStackTrace();
            System.out.println("This user does not exist!");
        }
    }


    public void removeFriend(String username) {
        friends.remove(username);
    }

    /*
    This is used for data persistence. This allows a long string
    from the database to be converted into a User object.
     */
    public User(String string) {
        this.canMakePost = true;
        string = string.substring(6, string.length() - 7); // trims <User> and </User>

        int index = string.indexOf("</Username>");
        this.username = string.substring(10, index);
        string = string.substring(index + 11); // trims ...</Username>;

        index = string.indexOf("</Password>");
        this.password = string.substring(10, index);
        string = string.substring(index + 11); // trims ...</Password>;

        index = string.indexOf("</Friends>");
        this.friends = Persistence.splitAtCommas(string.substring(9, index));
        string = string.substring(index + 10); // trims ...</Friends>;

        index = string.indexOf("</Blocked>");
        this.blockedUsers = Persistence.splitAtCommas(string.substring(9, index));
        string = string.substring(index + 10); // trims ...</Blocked>;
        String postsString = string; // this string is <Posts>...</Posts>;
        this.posts = Persistence.splitPosts(postsString);
    }

    public String toString() {
        String outputString = "<User>";
        outputString += "<Username>";
        outputString += this.username;
        outputString += "</Username>";

        outputString += "<Password>";
        outputString += this.password;
        outputString += "</Password>";

        outputString += "<Friends>";
        if (this.friends != null) {
            for (String username : this.friends) {
                outputString += username;
                outputString += ",";
            }
        }
        outputString += "</Friends>";

        outputString += "<Blocked>";
        if (this.blockedUsers != null) {
            for (String username : this.blockedUsers) {
                outputString += username;
                outputString += ",";
            }
        }
        outputString += "</Blocked>";

        outputString += "<Posts>";
        for (Post post : this.posts) {
            outputString += post.toString();
        }
        outputString += "</Posts>";

        outputString += "</User>";
        return outputString;
    }

}

