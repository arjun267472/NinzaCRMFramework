package campaign;

import org.testng.annotations.Test;

public class MyTest {
    @Test
    public void myTest(){
        String username= System.getProperty("username");
        System.out.println(username);
    }
}
