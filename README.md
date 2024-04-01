# how to run and compile project

## what did each of us work on

__Aarohi worked on the user class, databaseCode, and login Amrita - worked on all interfaces, interface test cases, and user interface design Asaad - worked on class test cases and submitted Vocareum workspace Peter - database, data validation, and helping with test cases Jeremy - reading file and converting everything back toString (reading methods)__

## Description of each class

### 1. Database class

       - Basic methods to search, add and remove data from the database....
       This is a static class with four primary functions to manage the database of users.
       
          User Jeremy = Database.createUser(username:"jgilhart", password:"12345678"); // this creates a new user, and returns that User.
          User Jeremy = Database.login(username:"jgilhart", password:"12345678"); // this logs in as an already existing user and returns that User.
          Database.writeFile("output.txt"); // this converts the entire user-post-comment database into a txt file.
          Database.readFile("output.txt"); // this re-instantiates the database from a txt file.

### 2. login class 
       - NOTE! this class has been merged into the Database.java file.
       -  the purpose of this class is for the users of this platform to be able to log in on our platform. We included username (String), password (String), validLogin (boolean), and user (User). The purpose of these variables are to ensure a user is able to create an account and ensure the users login credentials are unique to only the user and no one else. Username and password allow the user to create and customize their username and password, and validLogin allows for a "check process" to ensure the password and username meet the requirements and there is no duplication. To make sure it runs...


### 3. downvote Exception
       - The purpose of this class is to make sure that each user of this platform can only downvote once for each post. If a user clicks the downvote button multiple times for one person, this class will prevent the downvote count from increasing for that user. To make sure it runs...

### 4. upvote Exception
       - The purpose of this class is to make sure that each user of this platform can only upvote once for each post. If a user clicks the upvote button multiple times for one person, this class will prevent the upvote count from increasing for that user. To make sure it runs...

### 5. userValidationException
       - The purpose of this class is to make sure that username input/created by each user is valid, if it is not an error will be thrown. To make sure it runs...

### 6. User class
       - The User class implements UserInterface and incorporates username and password (both Strings), posts, friends, blockedUsers, visiblePosts (array lists), and a canMakePost (boolean). The purpose of the user class is to be able to create a profile for each user. This class allows the user to create a password, username, get (add/remove) friends, create, delete, hide, and comment on a post, block a user. To make sure it runs...
       This class includes fields for username, password, friends (people this user will see the posts of), 
       blocked_users (this user is blocking these people from adding this user as a friend), and posts (all posts made by this user.)
       This class contains most of the actions the user can make:
       user_obj.makePost(String text); // creates a new post
       user_obj.commentOnPost(Post post, String text); // creates a comment on a post.
       user_obj.upvote(Post post); // attempts to upvote a post.
       user_obj.upvote(Comment comment); // attempts to upvote a comment.
       user_obj.downvote(Post post); // attempts to downvote a post.
       user_obj.downvote(Comment comment); // attempts to downvote a comment.
### 7. Post class
       - This class implements PostInterface. It stores a text (String), comment, upvotes, and downvotes as (ArrayList). The purpose of this class to ensure a user can create a post. To make sure it runs...
### 8. Comment class
       - This class implements CommentsInterface. It stores a poster adn text (String), comment, upvotes, and downvotes as (ArrayList). The purpose of this class to ensure a user can create comment and utilize the different features of commenting (upvoting and downvoting a comment). To make sure it runs...
### 9. UserInterface class
       - This class is the interface of the user and stores the functions implemented in the user class. To ensure this runs I created a testcase and created a main method under TestUserInterfaceRunner.java.
### 10. PostInterface class
       - This class is the interface of the Post and stores the functions implemented in the post class. To ensure this runs I created a testcase and created a main method under TestPostInterfaceRunner.java.
### 11. CommentInterface class
       -  This class is the interface of the Comment and stores the functions implemented in the Comment class. To ensure this runs I created a testcase and created a main method under TestCommentInterfaceRunner.java.
### 12. TestUser Class
       - The purpose of this class is to test the user interface.
### 13. TestPost Class
       -  The purpose of this class is to test the post interface.
### 14. TestComment Class
       -  The purpose of this class is to test the Comment interface.
       
       

       
