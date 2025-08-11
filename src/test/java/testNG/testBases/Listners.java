package testNG.testBases;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testNG.extentReports.ExtentReportsManager;


public class Listners extends TestBase implements ITestListener {

    @Override
    public void onStart(ITestContext context) {

        ExtentReportsManager.ExtentReportSetup();
    }

    @Override
    public void onTestStart(ITestResult result) {

        ExtentReportsManager.test = ExtentReportsManager.reports.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentReportsManager.test.log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentReportsManager.test.log(Status.FAIL, "Test Failed: " + result.getMethod().getMethodName());
        ExtentReportsManager.test.log(Status.FAIL, result.getThrowable());

        System.out.println(result.getMethod().getMethodName());
        getScreenshot(result.getMethod().getMethodName() + ".jpg");

        // if we wanna to have the name of the test in screenshot, we can use the below
        // code
        // System.out.println(result.getTestContext().getName() + " - " + result +
        // getMethod().getMethodName());
        getScreenshot(result.getTestContext().getName() + " - " + result.getMethod().getMethodName() + ".jpg");
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentReportsManager.test.log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportsManager.tearDownExtentReport();
    }
}
