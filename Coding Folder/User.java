import java.util.ArrayList;

/**
 * Post Class represents a post made by a user with a post message.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public class User implements UserInterface {

    private final String username;
    private final String password;
    private final ArrayList<Post> posts; // this is user's posts.
    private final ArrayList<String> friends; // these are usernames of people that I have followed...
    // ...They are the only people whose posts I see.
    private ArrayList<Post> hiddenPosts;
    private final ArrayList<String> blockedUsers; // usernames of users that I have blocked from friending me.
    private ArrayList<Post> visiblePosts; // the posts a user can see (posts made by their friends minus hidden posts)

    private Database database;

    /*
    This is used to create a new user. Requires username and password, and initially has no posts or friends.
     */
    public User(String username, String password, Database database) {
        this.username = username;
        this.password = password;
        this.posts = new ArrayList<Post>();
        this.friends = new ArrayList<String>();
        this.blockedUsers = new ArrayList<String>();
        this.database = database;
    }

    public void setDatabase(Database database) {
        this.database = database;
    }

    // getters and setters
    public String getUsername() {
        return username;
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

    // other methods
    public Post makePost(String post) {
        Post newPost = new Post(post);
        posts.add(newPost);
        return newPost;
    }

    public void deletePost(Post post) {
        posts.remove(post);
    }

    public Comment commentOnPost(Post post, String message) {
        Comment newComment = new Comment(this.username, message);
        post.addComment(newComment);
        return newComment;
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

    public void blockUser(String username) throws UserNotFoundException {
        User blockedUser = database.searchUser(username);
        if (blockedUser == null) {
            throw new UserNotFoundException("This user does not exist!");
        } else {
            try {
                blockedUser.removeFriend(this.getUsername());
            } catch (Exception e) {
                // this is normal, this just means blockedUser was not following me.
            }
        }
        this.blockedUsers.add(username);
    }

    public void addFriend(String username) throws UserNotFoundException, BlockedFriendException {
        User friendObj = database.searchUser(username);
        if (friendObj == null) {
            throw new UserNotFoundException("This user does not exist!");
        }
        ArrayList<String> blockedNames = friendObj.getBlockedUsers();
        if (blockedNames == null) {
            this.friends.add(username);
            return;

        }
        for (String blockedName : blockedNames) {
            if (blockedName.equals(this.username)) {
                throw new BlockedFriendException(String.format("You cannot befriend \"%s\", as they have blocked you!", username));
            }
        }
        this.friends.add(username);
    }


    public void removeFriend(String username) {
        friends.remove(username);
    }

    /*
    This is used for data persistence. This allows a long string
    from the database to be converted into a User object.
     */
    public User(String string) {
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


    public Post getRandomPost(Database database) throws NoPostAvailableException {
        // returns random one of my friend's post.
        if (this.friends.isEmpty()) {
            throw new NoPostAvailableException("You are not following anoyone!");
        }
        ArrayList<Post> friendsPosts = new ArrayList<>();
        for (String friendUsername : this.friends) {
            User friend = database.searchUser(friendUsername);
            if (!friend.posts.isEmpty()) {
                for (Post post : friend.posts) {
                    // add this post if it has not been hidden by anyone
                    if (post.getHiddenUsers().isEmpty()) {
                        post.setPoster(friendUsername);
                        friendsPosts.add(post);
                        continue;
                    }
                    // check if user has previously "hidden" this post.
                    Boolean isVisible = true;
                    for (String hiddenUser : post.getHiddenUsers()) {
                        if (hiddenUser.equals(username)) {
                            isVisible = false;
                            break;
                        }
                    }
                    // if user has not "hidden" the post, add to list.
                    if (isVisible) {
                        post.setPoster(friendUsername);
                        friendsPosts.add(post);
                    }
                }
            }
        }

        if (friendsPosts.isEmpty()) {
            throw new NoPostAvailableException("None of your friends have posted!");
        }

        int index = (int) (Math.random() * friendsPosts.size());
        return friendsPosts.get(index);
    }

    public Post getRandomMyPost() throws NoPostAvailableException {
        // returns random one of my post.

        if (this.posts.isEmpty()) {
            throw new NoPostAvailableException("You have not posted anything!");
        }


        int index = (int) (Math.random() * this.posts.size());
        Post randomPost = this.posts.get(index);
        randomPost.setPoster(username);
        return randomPost;
    }
}