import org.junit.runner.Result;  
import org.junit.runner.JUnitCore;  
import org.junit.runner.notification.Failure;

public class TestCommentInterfaceRunner { 
  public static void main (String[] args) {
  Result commentInterfaceTestingResult = JUnitCore.runClasses(TestComment.class);  
          
      for (Failure failCase : commentInterfaceTestingResult.getFailures()) {  
         System.out.println(failCase.toString());  
      }  
          
      System.out.println(commentInterfaceTestingResult.wasSuccessful());

}

}

