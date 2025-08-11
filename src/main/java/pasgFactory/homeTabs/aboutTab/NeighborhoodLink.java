package pasgFactory.homeTabs.aboutTab;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import java.util.Arrays;
import java.util.List;
import java.util.Set;


public class NeighborhoodLink {

    public WebDriver driver;
    Actions actions;

    public NeighborhoodLink(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }

    public void moveOverAboutTab() throws InterruptedException {
        WebElement aboutTab = driver.findElement(By.id("comp-ii8ja49g1"));
        Thread.sleep(2000);
        actions.moveToElement(aboutTab).perform();
        //aboutTab.click();
    }

    public void hoverAndClickNeighborhoodLink(){
        WebElement neighborhoodLink = driver.findElement(By.xpath("//*[@id='comp-ii8ja49gmoreContainer0']/a"));
        actions.moveToElement(neighborhoodLink).perform();
        neighborhoodLink.click();
    }

    public void clickAndCloseAllLinks() throws InterruptedException {
        // Store the current window handle (parent)
        String parentWindow = driver.getWindowHandle();

        // Define locators for all 5 links
        List<By> linkLocators = Arrays.asList(
                By.xpath("//a[normalize-space()='Charles Beatley Public Library']"),
                By.xpath("//a[normalize-space()='West End Village']"),
                By.xpath("//a[normalize-space()='Kennedy Center']"),
                By.xpath("//a[normalize-space()='National Theatre']"),
                By.xpath("//a[@href='http://www.si.edu/']")
        );

        for (By locator : linkLocators) {
            // Click the link (assumes it's already visible and clickable)
            WebElement link = driver.findElement(locator);
            link.click();

            // Wait for new window to open
            Thread.sleep(1000); // Can be replaced with WebDriverWait for robustness

            // Switch to the newly opened window
            Set<String> allWindows = driver.getWindowHandles();
            for (String windowHandle : allWindows) {
                if (!windowHandle.equals(parentWindow)) {
                    driver.switchTo().window(windowHandle);
                    break;
                }
            }

            // Optionally, wait for the page to load or perform assertions
            Thread.sleep(1000); // simulate reading time or wait for content

            // Close the new window
            driver.close();

            // Switch back to the original window
            driver.switchTo().window(parentWindow);

            Thread.sleep(500); // small wait before moving to next link
        }
    }
}

//    public void moveOverAboutTabAndNeighborhoodLink(){
//        WebElement neighborhoodLink = driver.findElement(By.id("comp-ii8ja49gmoreContainer0"));
//        actions.moveToElement(neighborhoodLink).perform();
//        neighborhoodLink.click();
//    }
//    public void clickCharlesBeatleyLibrary(){
//        driver.findElement(By.xpath
//                ("//a[normalize-space()='Charles Beatley Public Library']")).click();
//    }
//    public void clickWestEndVillage(){
//        driver.findElement(By.xpath
//                ("//a[normalize-space()='West End Village']")).click();
//    }
//    public void clickKennedyCenter(){
//        driver.findElement(By.xpath
//                ("//a[normalize-space()='Kennedy Center']")).click();
//    }
//    public void clickNationalTheater(){
//        driver.findElement(By.xpath
//                ("//a[normalize-space()='National Theatre']")).click();
//    }
//    public void clickSmithsonianMuseum(){
//        driver.findElement(By.xpath
//                ("//a[@href='http://www.si.edu/']")).click();
//    }

