public class JeremyTest {
    public static void main(String[] args) throws userValidationException, userNotFoundException {
        try {
            User jeremy = Database.createUser("jgilhart", "12345678");
            User dunsmore = Database.createUser("Prof_DUNSMORE", "IUSUCKS");

            //Comment myComment = new Comment("Me too, Prof Dunsmore!");

            System.out.println(dunsmore);

            System.out.println(jeremy);
            jeremy.addFriend("Prof_DUNSMORE");
            jeremy.addFriend("Dithi");
            Post newPost = dunsmore.makePost("I love CS180!!!");
            jeremy.upvote(newPost);
            Comment jeremyComment = jeremy.commentOnPost(newPost,"I do too, Prof D.");
            dunsmore.upvote(jeremyComment);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            Database.writeFile("output.txt");
            Database.readFile("output.txt");
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            User jeremy_new_session = Database.login("jgilhart", "12345678");
            User dunsmore_new_session = Database.login("Prof_DUNSMORE", "IUSUCKS");
            System.out.println(jeremy_new_session);
            System.out.println(dunsmore_new_session);
        } catch (LoginFailedException e) {
            System.out.println(e.getMessage());
        }

    }
}
