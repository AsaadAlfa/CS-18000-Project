import org.junit.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class ClientServerTest {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Server(4242));
        Thread t2 = new Thread(new Client(4242));
        t1.start();
        t2.start();

    }
}
