# CS-18000-Project
All of the classes we write could be seen in the repository. Once everyone decided what they want to work on, we should all be able to modify or correct each other's code.


1- The assignment for the team is to build a fully functioning Social Media Platform.

2- Every team needs to implement some form of user profile, a way to search for users, a way to view users, and a way to add, remove, and block friends.

3- Each team can choose to implement either a news feed or a direct messaging system.

4- Functionality and appearance will both be a part of the grading criteria for the project.

# The Project's Requirments

*** Every program class must have a dedicated interface.

*** Every class must have its own comprehensive JUnit test case.

*** The software must be implemented over Network IO.

*** All computation must be carried out on the server side of the software.

*** The server must support multiple client logins.

*** The server/database must be thread safe.

*** All data must be stored in a server-side database.

*** The database must persist after reboots (reads and writes data to hard disk from memory).

*** The client must have a fully functional GUI. Note: A complex, fully functional GUI is required. You may only use simple GUIs where they are appropriate.

*** The software should not crash - major crashes could result in substantial loss of points. 

# Phase One

building the entire database side of the project including interfaces and test cases. Forward thinking is strongly encouraged. Questions such as: What are we storing? How are we accessing it? What are we calculating? All should be addressed during this stage. Project 3 was an example of a database. HW10 covers techniques on how to make the database thread safe. Remember the database will only be interacting with a single server; however, that server will be interacting with multiple clients simultaneously. A README.txt file is required with each phase and should be submitted in the Vocareum workspace alongside any java files. See documentation bellow.

# Phase Two

design and implement the server by linking it to the database and to start work on the client side of the program. Again, forward thinking is strongly encouraged, remember the team will be required to add a GUI to their client. The client should only communicate with the server, all computation should be handled on the server side of the software. A README.txt file is required with each phase and should be submitted in the Vocareum workspace alongside any java files. See documentation bellow.

# Phase Three

design and implement a GUI for the client. This will be the user facing side of your team’s social media platform. This will also be the last chance for the team to make any changes to previously implemented parts of the program. A README.txt file is required with each phase and should be submitted in the Vocareum workspace alongside any java files. See documentation bellow.
