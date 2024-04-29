# how to run and compile project

* Please compile all java classes before running. To run this project, there are two steps you need to perform.

1) First, you need to run Server.java. This is where all of the relevant objects will be managed.

2a) Second, you need to run ClientGUI.java. This will connect to the Server and build GUI's through which user input and output is managed. 

2b) Instead, you could run Client.java if you wish to run the program without GUI's, instead relying on terminal input/output.

## what did each of us work on

//PHASE 3
_Aarohi - worked on client interface, presentation, and writing Amrita-worked on readme, server interface, and writing. Asaad- submitted project and wrote how to compile in read me. Peter- worked on GUIs. Jeremy - helped peter with GUIs.
//PHASE 2
_Aarohi - worked on client class. Amrita-worked on server class, readme, and client. Asaad- test cases and submitted project. Peter- worked on database interface, database, and server. Peter- worked on test cases (making sure code compiled), and database.
Jeremy - Created Client Class, finished Client class. Rewrote Server class.

//PHASE 1
__Aarohi worked on the user class, databaseCode, and login Amrita - worked on all interfaces, interface test cases, and user interface design Asaad - worked on class test cases and submitted Vocareum workspace Peter - database, data validation, and helping with test cases Jeremy - reading file and converting everything back toString (reading methods)__

## Description of each class

### 1. Database class and Login class
       - Basic methods to search, add and remove data from the database....
       This is a static class with four primary functions to manage the database of users.
       - create user method essentially creates a user making sure that the username & password
         is appropriate and meets the requirements if not an error is thrown
       - removeUser method essentially allows the current user to remove another user if not an error is thrown
       - searchUser essentially allows the current user to search another user if not an error is thrown
       - login method essentially allows and ensures that a user is able to login if not an error is thrown
       - readFile allows information on the platform to be read if not an error is thrown
       - writeFile allows information on platform to be written
   

### 2. DatabaseTest
       - to ensure the database class runs, we tested each and every method using try catch
       - createUser1 checks to allows an account to be created for a user if not an error is thrown
       - createUser2 checks to allows 2 accounts to be created at once if not an error is thrown
       - createUser3  checks to make sure the username is valid if not an error is thrown
       - createUser4  checks to make sure the password is valid if not an error is thrown
       - logintest1 checks to make sure 2 users can create an account at once if not an error is thrown
       - logintest2 checks to make sure there is no already existing username if not an error is thrown
       - logintest2 checks to see if password is correct if not an error is thrown
       - searchtest1 checks to make sure a user is searchable if not an error is thrown
       - searchtest2 checks to see if the user is exists or not if not an error is thrown
       - readwritetest1 checks the readFile
       -full databasetest1 checks to make sure all methods in database work
       
### 3. DatabaseInterface
       - has the interface for database class

### 4. downvote Exception
       - The purpose of this class is to make sure that each user of this platform can only downvote once for each post. If a user clicks the downvote button multiple times for one person, this class will prevent the downvote count from increasing for that user. 

### 5. upvote Exception
       - The purpose of this class is to make sure that each user of this platform can only upvote once for each post. If a user clicks the upvote button multiple times for one person, this class will prevent the upvote count from increasing for that user. 

### 6. Exceptions
       - The purpose of this class is to make sure that username input/created by each user is valid, if it is not an error will be thrown. 

### 7. User class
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

 ### 8. UserInterface class
       - This class is the interface of the user and stores the functions implemented in the user class. 

### 9. UserTest 
       - this class checks to make sure all methods in user class work
       - getusernametest checks to make sure getUsername function works if not an error is thrown
       - getpasswordtest checks to make sure getPassword function works if not an error is thrown
       - getposttest checks to make sure getPost function works if not an error is thrown
       - makeposttest checks to make sure makePost function works if not an error is thrown
       - deleteposttest checks to make sure deletepost function works if not an error is thrown
       - upvoteposttest checks to make sure upvoteposttest function works if not an error is thrown
       - downvoteposttest checks to make sure downvoteposttest function works if not an error is thrown
       - upvotecommenttest checks to make sure upvotecommenttest function works if not an error is thrown
       - downvotecommenttest checks to make sure downvotecommenttest function works if not an error is thrown
       - hideposttest checks to make sure hideposttest function works if not an error is thrown
       - blockusertest checks to make sure blockusertest function works if not an error is thrown
       - removefriendtest checks to make sure removefriendtest function works if not an error is thrown
       - addfriendtest checks to make sure addfriendtest function works if not an error is thrown
       
### 10. Post class
       - This class implements PostInterface. It stores a text (String), comment, upvotes, and downvotes as (ArrayList). The          purpose of this class to ensure a user can create a post. To make sure it runs we incorporated a post test class             with test cases

### 11. PostInterface class
       - This class is the interface of the Post and stores the functions implemented in the post class. To ensure this runs I created a testcase and created a main method under TestPostInterfaceRunner.java.

### 12. PostTest 
       - newposttest1 checks to make sure if we can create a post function works if not an error is thrown
       - newposttest2checks to make sure if we can create a post from persistence datafunction works if not an error is              thrown
       - newposttest3 checks to make sure if we can create a post from user function works if not an error is thrown
       - newposttest4 checks to make sure if that specific characters can't be used if not an error is thrown
       - addcommenttest checks to make sure if we can create a comment function works if not an error is thrown
       - upvote checks to make sure if we can upvote a post function works if not an error is thrown
       - downvote checks to make sure if we can downvote a post function works if not an error is thrown
       - getString checks to make sure if we can caption a post function works if not an error is thrown
       - getcomments checks to make sure if we can comment a post function works if not an error is thrown
       - hiddenUsersTest checks to make sure if we can hide users function works if not an error is thrown
       
### 13. Comment
       - This class implements CommentsInterface. It stores a poster adn text (String), comment, upvotes, and downvotes as (ArrayList). The purpose of this class to ensure a user can create comment and utilize the different features of commenting (upvoting and downvoting a comment). 

### 14. CommentInterface
       -  This class is the interface of the Comment and stores the functions implemented in the Comment class.
       
### 15. CommentTest
       - newcommenttest1 checks to make sure if we can comment a comment (reply) function works if not an error is thrown
       - newcommenttest2 checks to make sure if we can comment a post function works if not an error is thrown
       - newcommenttest3 checks to make sure special characters are removed from comments function works if not an error is          thrown
       - commentPersistence checks to make sure there are no limits to comments function works if not an error is thrown
       - upvoteTest checks to make sure we can upvote a comment function works if not an error is thrown
       - downvotetest checks to make sure downvote a comment function works if not an error is thrown
       

### 16. BlockedFriendException
       - creates an exception for when we are unsuccessful in blocking a user

### 17. InvalidCharactersException
       - creates an exception for when invalid characters are present

### 18. InvalidCommentException
       - creates an exception for when there are invalid comments

### 19. InvalidDataException
       - creates an exception for when there is invalid data

### 20. InvalidPostException
       - creates an exception for when we are unsuccessful in creating a post

### 21. InvalidUserException
       - creates an exception for when there is an invalid user

### 22. LoginFailedException
       - creates an exception with login is failed
       
### 23. UserNotFoundException
       - creates an exception when user isn't found
       
### 24. UsernameAlreadyExistsException
       - creates an exception when trying to create an account with a username that's already taken
       
       
### 25. NoPostAvailableException
       - creates an exception when trying to view posts, but no friends have posted yet.
       
### 26. persistence
       - ensures that specific characters won't be taken
       - incorporated array lists
### 27. PersistenceTest
       - tests the methods in persistence class
### 28. Persistence Interface
       - This class is the interface of the Persistence and stores the functions implemented in the Persistence class.

### 29. ClientGUI
       - client-side where the user can press buttons and view information through GUI's, and communicate to the server.
       
### 30. Client
       - client-side where the user can type input that will be sent to the server. The client only has access to strings, not objects.
### 31. Client Interface
       - This class is the interface of the Client and stores the functions implemented in the Client class.
### 32. Server
       - receives instructions from client on what actions to perform. This server-side manages the database. Manages instances of database, users, posts, and comments.
### 33. Server Interface
       - This class is the interface of the Server and stores the functions implemented in the Server class.
### 34. GUI
       - The GUI class is the one we used to test our design of each APP page. We implemented our GUI in the ClientGUI class. For the GUI design, We used complex GUI for all our pages with Swing and AWT as tools. We also used Grid layout as a layout management tool for component layouts on each page. In the process of implementing button functions, we have encountered some concurrency issues. Nothing happened after we pressed the buttons. Our solution is to put actions we need to take inside every ActionListener instead of calling the GUI page as a method in the Client class.
       
       

       
