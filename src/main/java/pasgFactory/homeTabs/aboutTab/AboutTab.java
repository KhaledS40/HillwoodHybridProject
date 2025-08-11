package pasgFactory.homeTabs.aboutTab;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class AboutTab {

    WebDriver driver;
    public AboutTab(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
    }

    @FindBy(id = "comp-ii8ja49g1")
    WebElement aboutTab;

    @FindBy(xpath = "//h2[normalize-space()='FLOOR PLANS']")
    WebElement pageTitle;

    @FindBy(xpath = "//span[normalize-space()='See Aspen Layout']")
    WebElement aspenLink;

    @FindBy(xpath = "//span[normalize-space()='See Birch Layout']")
    WebElement birchLink;

    @FindBy(xpath = "//span[normalize-space()='See Chestnut Layout']")
    WebElement chestnutLink;

    @FindBy(xpath = "//span[normalize-space()='See Chestnut Loft']")
    WebElement loftLink;


    public void clickAboutTab() {
        aboutTab.click();
    }

    public void clickLinkAndClose(String linkText) {
        String originalWindow = driver.getWindowHandle();

        WebElement link = null;
        switch (linkText.toLowerCase()) {
            case "aspen":
                link = aspenLink;
                break;
            case "birch":
                link = birchLink;
                break;
            case "chestnut":
                link = chestnutLink;
                break;

        }
        if (link != null) {
            link.click();
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(originalWindow)) {
                    driver.switchTo().window(handle);
                    driver.close();
                    break;
                }
            }
            driver.switchTo().window(originalWindow);
        }
    }
    public void clickLoftLink(){

        loftLink.click();
    }
}


