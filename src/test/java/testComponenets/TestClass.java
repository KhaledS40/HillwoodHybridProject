package testComponenets;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class TestClass {

    @Test
    public void runText() throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hillwoodatlandmark.com");
        Actions actions = new Actions(driver);

        WebElement aboutTab = driver.findElement(By.id("comp-ii8ja49g1"));
        Thread.sleep(2000);
        actions.moveToElement(aboutTab).perform();

        WebElement mapLink = driver.findElement(By.id("comp-ii8ja49gmoreContainer1"));

        actions.moveToElement(mapLink).perform();
        mapLink.click();
        Thread.sleep(2000);

        List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
        System.out.println("Total iframes: " + iframes.size());

        for (int i = 0; i < iframes.size(); i++) {
            System.out.println("Switching to iframe index: " + i);
            driver.switchTo().frame(i);
            // Check title or a known element
            System.out.println("Title in iframe: " + driver.getTitle());
            driver.switchTo().defaultContent();

        }
            WebElement toggleiew = driver.findElement(By.xpath("//*[@id='map_canvas']/div/div[3]/div[7]/button"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='map_canvas']/div/div[3]/div[7]/button")));
        toggleiew.click();

        actions.sendKeys(Keys.ESCAPE).perform();
        System.out.println("this is after pressing Escape");

        WebElement mapIcon = driver.findElement(By.cssSelector("#BA24778C-27E6-47D6-878B-D38650341584"));




    }
}