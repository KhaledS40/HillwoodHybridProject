package pasgFactory.homeTabs.newsTab;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.JavascriptExecutor;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;


public class NewsTab {

    public WebDriver driver;
    public NewsTab(WebDriver driver){

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "comp-ii8ja49g2")
    WebElement newsTab;

    public void clickTabNews(){

        newsTab.click();
    }
    public void scrollDown() {
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//        Actions actions = new Actions(driver);
//        actions.sendKeys(Keys.PAGE_DOWN).perform();
    }
    public void takeScreenShot(String filePath){
        // Cast driver to TakesScreenshot
        TakesScreenshot ts = (TakesScreenshot)driver;

        // Take screenshot and store as file
        File srcFile = ts.getScreenshotAs(OutputType.FILE);

        try {
            // Copy file to destination
            Files.copy(srcFile.toPath(), Paths.get(filePath));
            System.out.println("Screenshot saved to: " + filePath);
        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());

        }
    }
}
