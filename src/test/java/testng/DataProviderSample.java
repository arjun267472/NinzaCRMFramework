package testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderSample {
    @DataProvider
    public Object[][] loginDetails(){
        Object[][] ob=new Object[3][2];
        ob[0][0]="abc";
        ob[0][1]="abc123";
        ob[1][0]="def";
        ob[1][1]="def123";
        ob[2][0]="ghi";
        ob[2][1]="ghi123";
        return ob;
    }
    @Test(dataProvider = "loginDetails")
    public void login(String un,String pw){
        System.out.println(un+"===="+pw);
    }

}
