package listenerutility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import configuration.BaseClass;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.*;

import java.util.Date;

public class ListenerImplementation implements ITestListener, ISuiteListener {
    public ExtentReports report;
    public ExtentSparkReporter spark;
    public ExtentTest test;

    @Override
    public void onStart(ISuite suite) {
        Reporter.log("report config",true);
        Date date=new Date();
        String newdate= date.toString().replace(" ","_").replace(":","_");
        spark=new ExtentSparkReporter("./advanceReport/report_"+newdate+".html");
        spark.config().setDocumentTitle("CRM");
        spark.config().setReportName("Ninza CRM Reports");
        spark.config().setTheme(Theme.DARK);
        report=new ExtentReports();
        report.attachReporter(spark);
        report.setSystemInfo("os","windows10");
        report.setSystemInfo("browser","edge");
    }

    @Override
    public void onFinish(ISuite suite) {
        report.flush();
        Reporter.log("report backup",true);
    }

    @Override
    public void onTestStart(ITestResult result) {
        test= report.createTest(result.getMethod().getMethodName());
        test.log(Status.INFO,"===Execution has started");
        Reporter.log("execution started",true);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Reporter.log("execution successfully done",true);
        test.log(Status.PASS,"===Execution has started");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testname=result.getMethod().getMethodName();
        Reporter.log("execution failed",true);
        Date date = new Date();
        String newdate= date.toString().replace(" ","_").replace(":","_");
        TakesScreenshot ts=(TakesScreenshot) BaseClass.sdriver;
        String src = ts.getScreenshotAs(OutputType.BASE64);
        test.addScreenCaptureFromBase64String(src,testname+newdate);
        test.log(Status.FAIL,"===Execution Failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Reporter.log("execution skipped",true);
        test.log(Status.SKIP,"===Execution skipped");
    }
}
