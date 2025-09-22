package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
    public int toGetRandomNum(){
        Random random = new Random();
        int num = random.nextInt(5000);
        return num;
    }
    public String toGetCurrentDate(){
        Date date = new Date();
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd-MM-yyyy");
        String currentdate = simpleDateFormat.format(date);
        return currentdate;
    }
    public String toGetExpectedDate(){
        Date date = new Date();
        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd-MM-yyyy");
        simpleDateFormat.format(date);
        Calendar calendar=simpleDateFormat.getCalendar();
        calendar.add(calendar.DAY_OF_MONTH,30);
        String expecteddate= simpleDateFormat.format(calendar.getTime());
        return expecteddate;
    }
}
