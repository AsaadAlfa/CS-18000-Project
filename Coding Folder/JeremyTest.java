public class JeremyTest {
    public static void main(String[] args) throws userValidationException, userNotFoundException {
        User jeremy = Database.createUser("jgilhart", "12345678");
        User dunsmore = Database.createUser("Prof_DUNSMORE", "IUSUCKS");
        jeremy.addFriend("Prof_DUNSMORE");
        jeremy.addFriend("Dithi");
        dunsmore.makePost("I love CS180!!!");

        //Comment myComment = new Comment("Me too, Prof Dunsmore!");

        System.out.println(jeremy);
    }
}
