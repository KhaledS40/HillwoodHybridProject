package pasgFactory.homePageLinks;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class HomePageLinks {

    public WebDriver driver;
    public HomePageLinks(WebDriver driver){

        PageFactory.initElements(driver, this);
        this.driver = driver;
    }

    @FindBy(xpath = "//a[normalize-space()='Hillwood at Landmark']")
    WebElement pageTitle;

    @FindBy(xpath = "//span[contains(text(),'a condominium community')]")
    WebElement condoTitle;

    @FindBy(id = "comp-ii8ja49g0")
    WebElement homeTab;

    @FindBy(id = "comp-ii8ja49g1")
    WebElement aboutTab;

    @FindBy(id = "comp-ii8ja49g2")
    WebElement newsTab;

    @FindBy(id = "comp-ii8ja49g3")
    WebElement faqTab;

    @FindBy(id = "comp-ii8ja49g4")
    WebElement linksTab;

    @FindBy(id = "comp-ii8ja49g5")
    WebElement contactsTab;

    @FindBy(css = ".wJVzSK.wixui-button__label")
    WebElement faceBookLink;

    @FindBy(xpath = "//*[@id='comp-iia3vcpw']/p/span")
    WebElement hillWoodMark;

    public void verifyPageTitle(){
        String actualTitle = driver.getTitle();
        String expectTitle = "HOME | Hillwood at Landmark";
        Assert.assertEquals(actualTitle, expectTitle, "HOME | Hillwood at Landmark");
    }
    public void verifyCondoTitle(){
        String actualTitle = driver.getTitle();
        String expectedTitle = "HOME | Hillwood at Landmark";
        Assert.assertEquals(actualTitle, expectedTitle, "HOME | Hillwood at Landmark");
    }
    public void clickAboutTab() {

        aboutTab.click();
    }
    public void clickNewsTab(){

        newsTab.click();
    }
    public void clickFAQsTab(){

        faqTab.click();
    }
    public void clickLInksTab(){

        linksTab.click();
    }
    public void clickContactTab(){

        contactsTab.click();
    }
    public void clickHomeTab(){

        homeTab.click();
    }
    public void clickFaceBookLink(){
        JavascriptExecutor js =(JavascriptExecutor)driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        faceBookLink.click();
        driver.navigate().back();
    }
    public void clickVerifyHillWoodMark(){

        JavascriptExecutor js =(JavascriptExecutor)driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        String condoTradeMark = hillWoodMark.getText();
        System.out.println(condoTradeMark);
    }
}
