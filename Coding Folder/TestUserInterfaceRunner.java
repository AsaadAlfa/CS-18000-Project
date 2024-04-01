import org.junit.runner.Result;
import org.junit.runner.JUnitCore;
import org.junit.runner.notification.Failure;

public class TestUserInterfaceRunner {
    public static void main (String[] args) {
        Result userInterfaceTestingResult = JUnitCore.runClasses(TestUser.class);

        for (Failure failCase : userInterfaceTestingResult.getFailures()) {
            System.out.println(failCase.toString());
        }

        System.out.println(userInterfaceTestingResult.wasSuccessful());

    }

}

