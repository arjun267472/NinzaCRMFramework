package testng;

import org.testng.annotations.Test;
//dependsontest
public class Program1 {
    @Test
    public void a11(){
        System.out.println("a11");
    }
    @Test(dependsOnMethods = "a11")
    public void a12(){
        System.out.println("a12");
    }
    @Test(dependsOnMethods = {"a11","a12"})
    public void c00(){
        System.out.println("c00");
    }
    @Test
    public void d11(){
        System.out.println("d11");
    }
    @Test
    public void c11(){
        System.out.println("c11");
    }
}
