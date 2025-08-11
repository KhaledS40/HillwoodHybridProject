package testComponenets;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


public class TestReportUtil {

    private static final String REPORT_DIR = System.getProperty("user.dir") + "/test-reports/";

    public static void captureScreenshot(WebDriver driver, String testName) {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String destPath = REPORT_DIR + testName + "_FAIL_" + timestamp + ".png";

        try {
            FileUtils.copyFile(srcFile, new File(destPath));
            System.out.println("❌ Screenshot captured: " + destPath);
        } catch (IOException e) {
            System.out.println("⚠️ Failed to save screenshot: " + e.getMessage());
        }
    }

    public static void logPass(String testName) {
        System.out.println("✅ TEST PASSED: " + testName);
        // Append to a report file or logging framework if needed
    }

    public static void logFail(String testName, Throwable error) {
        System.out.println("❌ TEST FAILED: " + testName);
        if (error != null) {
            System.out.println("⚠️ Error message: " + error.getMessage());
        }
        // Append to a report file or logging framework if needed
    }
}