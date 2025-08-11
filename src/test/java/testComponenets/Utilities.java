package testComponenets;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;



public class Utilities {

    public static void scrollDown(WebDriver driver) {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public static void takeScreenShot(WebDriver driver, String filePath) {
        // Cast driver to TakesScreenshot
        TakesScreenshot ts = (TakesScreenshot) driver;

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



//    public static void switchToMapIframe(WebDriver driver) {
//        driver.switchTo().frame( frameID);
//        new WebDriverWait(driver, Duration.ofSeconds(10))
//                .until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameID));

}