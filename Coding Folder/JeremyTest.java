public class JeremyTest {
    public static void main(String[] args) {
        User jeremy = new User("jgilhart", "12345678");
        jeremy.addFriend("Prof_Dunsmore");
        jeremy.makePost("I love CS180!!!");
        System.out.println(jeremy);
    }
}
