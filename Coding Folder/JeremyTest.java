public class JeremyTest {
    public static void main(String[] args) throws userValidationException, userNotFoundException {
        User jeremy = Database.createUser("jgilhart", "12345678");
        User dunsmore = Database.createUser("Prof_DUNSMORE", "IUSUCKS");
        jeremy.addFriend("Prof_DUNSMORE");
        jeremy.addFriend("Dithi");
        Post newPost = dunsmore.makePost("I love CS180!!!");
        jeremy.commentOnPost(newPost,"I do too, Prof D.");

        //Comment myComment = new Comment("Me too, Prof Dunsmore!");

        System.out.println(dunsmore);

        System.out.println(jeremy);
        try {
            Database.writeFile("output.txt");
            Database.readFile("output.txt");
        } catch (Exception e) {
            e.printStackTrace();
        }

        User jeremy_new_session = Database.login("jgilhart", "12345678");
        User dunsmore_incorrect_password = Database.login("Prof_DUNSMORE", "LoveIU");
        System.out.println(jeremy_new_session);
        System.out.println(dunsmore_incorrect_password);

    }
}
