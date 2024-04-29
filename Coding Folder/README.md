IGNORE THIS FILE.

Please see README.md located outside of Coding Folder.

// how to run and compile project

// what did each of us work on

Aarohi - worked on the user class, databaseCode, and login
Amrita - worked on all interfaces, interface test cases, and user interface design
Asaad -  worked on class test cases and submitted Vocareum workspace
Peter -  data validation, helping with test cases
Jeremy - reading file and converting everything back toString (reading methods)


// Important methods moving forward.
There are several methods in each class. As we begin the next phases of the project, there is no reason to be calling certain functions (i.e. a post should not be created as just a new Post();, it should be created with User.makePost(); )
The following functions should be called by the server or by the client as we begin working on the server-client interface and GUI.

1) Database database = new Database();
a database object should be initialized at the start of every session. Only one database object should be initialized.

2) User user = database.createUser(String username, String password);
this creates a new user and saves it to the instance user. if the user cannot be created, an error is thrown and user is set to null.

3) User user = database.login(String username, Sring password);
attempts to login to an already created user. If invalid login information, an error is thrown and user is set to null.

5) user.addFriend(String username);
this attempts to add username as a friend to the user instance. in order for user to see the posts of his/her friends, (s)he must user.addFriend(friends_username);

6) user.upvote(Post post);
this is the way a user upvotes a post.

7) user.upvote(Comment comment);
this is the way a user upvotes a comment.

8) user.downvote(Post post);
this is the way a user downvotes a post.

9) user.downvote(Comment comment);
this is the way a user downvotes a comment.

10) user.commentOnPost(Post post);
this is the way a user comments on a post.

11) user.hidePost(Post post);
this is the way a user hides a post.

12) database.writeFile(filename);
this writes all of the database data (users, posts, comments, upvotes, downvotes, hidden_users) to a file. this should be done (atleast) at the end of a client session

13) database.readFile(filename);
this reads all of the database data from a file.
this should be done at the very beginning of a session after initializing a new database.

// Description of each class
1) Comment class: implements CommentsInterface, the purpose of this class is for
   the users of this platform to be able to comment on posts. We included CommentUpvotes
   CommentDownvotes that will allow users to either upVote or downVote a comment/post. To make sure
   
   
2) Database class:
   
4) login class
5) downvote Exception
6) upvote Exception
7) 
