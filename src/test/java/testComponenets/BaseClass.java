package testComponenets;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;


public class BaseClass {

    public static WebDriver driver;
    public static String currentTestName; // just added
    public Properties prop;

    /*
    this method initialize the driver and also getting the url and browser from config file
     */
    public WebDriver initializeDriver() throws IOException {

        prop = new Properties();
        FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\configFile\\config.properties");
        prop.load(file);

        String browserName = System.getProperty("browser", prop.getProperty("browser")).toLowerCase();
        String headlessValue = System.getProperty("headless", prop.getProperty("headless")).toLowerCase();
        boolean isHeadless = headlessValue.equals("true");

        switch (browserName) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (isHeadless) chromeOptions.addArguments("--headless=new", "--disable-gpu");
                driver = new ChromeDriver(chromeOptions);
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (isHeadless) edgeOptions.addArguments("--headless=new", "--disable-gpu");
                driver = new EdgeDriver(edgeOptions);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (isHeadless) firefoxOptions.addArguments("--headless");
                driver = new FirefoxDriver(firefoxOptions);
                break;

            default:
                throw new RuntimeException("Browser not supported: " + browserName);
        }

        driver.manage().window().maximize();
        driver.navigate().to(prop.getProperty("url"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;

    }

    // new methods for reports
    public void startTest(String testName) {
        currentTestName = testName;
        System.out.println("🟢 STARTING TEST: " + testName);
    }

    public void endTest(boolean isPassed) {
        if (isPassed) {
            TestReportUtil.logPass(currentTestName);
        } else {
            TestReportUtil.captureScreenshot(driver, currentTestName);
            TestReportUtil.logFail(currentTestName, null);
        }
    }

    /*
    this method close down the browser after running the tests
     */
    public void tearDown(){
        if (driver != null) {
            System.out.println("Quitting driver");
            driver.quit();
            driver = null;  // reset driver reference
        }
    }
}
