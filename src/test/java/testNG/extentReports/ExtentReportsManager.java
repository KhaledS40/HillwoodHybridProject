package testNG.extentReports;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtentReportsManager {

    public static ExtentReports reports;
    public static ExtentTest test;
    public static ExtentSparkReporter spark;

    public static void ExtentReportSetup(){
        spark = new ExtentSparkReporter("./reports/testReport.html");
        reports = new ExtentReports();
        reports.attachReporter(spark);

        spark.config().setDocumentTitle("Test Results");
        spark.config().setReportName("Automation Tests Result");

        reports.setSystemInfo("Tester", "Khaled");
        reports.setSystemInfo("Browsesr", "Edge");
        reports.createTest("TestReport");
    }

    public static void tearDownExtentReport(){
        if (reports != null){
            reports.flush();
        }
    }
}
