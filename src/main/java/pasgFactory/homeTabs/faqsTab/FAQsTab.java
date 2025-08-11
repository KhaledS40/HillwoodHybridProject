package pasgFactory.homeTabs.faqsTab;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;


public class FAQsTab {

    public WebDriver driver;
    Actions actions;
    public FAQsTab(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "comp-ii8ja49g3")
    WebElement faqTab;

//    @FindBy(xpath = "//*[@id='accordion']/ul/li[1]/div/div/button/div/div[2]")
//    WebElement faqToggle1;
//
//    @FindBy(xpath = "//*[@id='accordion']/ul/li[2]/div/div/button/div/div[2]")
//    WebElement faqToggle2;
    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    private List<WebElement> faqToggles;


    @FindBy(xpath = "//*[@id='tab1']")
    WebElement associationEmailAndTextingLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    WebElement emailAndTextToggle;

    @FindBy(id = "tab2")
    WebElement hillWoodFacebookPageLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    WebElement hillWoodLinkToggle;

    @FindBy(id = "tab3")
    WebElement condoOwnersLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    private List<WebElement> condoOwnerToggles;


//    @FindBy(xpath = "//*[@id='accordion']/ul/li[1]/div/div/button/div/div[2]")
//    WebElement condoOwnerToggle1;
//
//    @FindBy(xpath = "//*[@id='accordion']/ul/li[2]/div/div/button/div/div[2]")
//    WebElement condoOwnerToggle2;
//
//    @FindBy(xpath = "//*[@id='accordion']/ul/li[3]/div/div/button/div/div[2]")
//    WebElement condoOwnerToggle3;
//
//    @FindBy(xpath = "//*[@id='accordion']/ul/li[4]/div/div/button/div/div[2]")
//    WebElement condoOwnerToggle4;
//
//    @FindBy(xpath = "//*[@id='accordion']/ul/li[4]/div/div/button/div/div[2]")
//    WebElement condoOwnerToggle5;

    @FindBy(id = "tab4")
    WebElement whatCondoOwnersLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    WebElement whatCondoOwnersToggle;

    @FindBy(id = "tab5")
    WebElement carTowingLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    private List<WebElement> carTowingToggles;


//    @FindBy(xpath = "//*[@id='accordion']/ul/li[1]/div/div/button/div/div[2]")
//    WebElement carTowingToggle1;
//
//    @FindBy(xpath = "//*[@id='accordion']/ul/li[2]/div/div/button/div/div[2]")
//    WebElement carTowingToggle2;

    @FindBy(id = "tab6")
    WebElement trashAndRecyclingLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    WebElement trashAndRecyclingToggle;

    @FindBy(id = "tab7")
    WebElement waterConservationLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    WebElement waterConservationToggle;

    @FindBy(id = "tab8")
    WebElement theClubHouseLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    WebElement theClubHouseToggle;

    @FindBy(id = "tab9")
    WebElement petsLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    WebElement petsToggle;

    @FindBy(id = "tab10")
    WebElement poolLink;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    WebElement poolToggle;

    @FindBy(id = "tab0")
    WebElement associationEmergencyLink;

//    @FindBy(xpath = "//*[@id='accordion']/ul/li[1]/div/div/button/div/div[2]")
//    WebElement emergencyToggle1;
//
//    @FindBy(xpath = "//*[@id='accordion']/ul/li[2]/div/div/button/div/div[2]")
//    WebElement emergencyToggle2;

    @FindBy(xpath = "//*[@id='accordion']/ul/li/div/div/button/div/div[2]")
    List<WebElement> emergencyToggles;


    @FindBy(xpath = "//*[@id='aaa']/div/div/div[2]/input")
    WebElement searchBox;

    public void clickFAQsTab(){
        faqTab.click();
    }
    public void toggleAllFaqDropdowns() throws InterruptedException {
        actions = new Actions(driver);

        for (WebElement toggle : faqToggles) {
            actions.moveToElement(toggle).perform(); // scroll into view
            toggle.click(); // open
            Thread.sleep(500); // wait

            toggle.click(); // close
        }
    }
    public void clickEmailAndTextNotification(){
        WebElement associationEmailText = driver.findElement(By.xpath("associationEmailAndTextingLink"));
        associationEmailText.click();
        for (int i=0; i<2; i++){
            emailAndTextToggle.click();
        }
    }
    public void clickHillWoodFacebookPage(){
        hillWoodFacebookPageLink.click();
        for (int i=0; i<2; i++){
            hillWoodLinkToggle.click();
        }
    }
    public void clickCondoOwners() {
        condoOwnersLink.click();
        for (WebElement toggle : condoOwnerToggles) {
            toggle.click();
            toggle.click(); // Only if needed twice
        }
    }
    public void clickWhatCondoOwners(){
        whatCondoOwnersLink.click();
    }
    public void clickWhatCondoOwnerToggle(){
        for (int i =0; i<2; i++) {
            whatCondoOwnersToggle.click();
        }
    }
    public void clickCarTowingLink(){
        carTowingLink.click();
        for (WebElement toggle : carTowingToggles) {
            toggle.click(); // open
            toggle.click(); // close
        }
    }
    public void clickTrashAndRecycleLink(){
        trashAndRecyclingLink.click();
        for (int i =0; i<2; i++) {
            trashAndRecyclingToggle.click();
        }
    }
    public void clickWaterConservation(){
        waterConservationLink.click();
        for (int i =0; i<2; i++) {
            waterConservationToggle.click();
        }
    }
    public void clickClubHouse(){
        theClubHouseLink.click();
        for (int i =0; i<2; i++) {
            theClubHouseToggle.click();
        }
    }
    public void clickPetsLink(){
        petsLink.click();
        for (int i =0; i<2; i++) {
            petsToggle.click();
        }
    }
    public void clickPoolsLink(){
        poolLink.click();
        for (int i =0; i<2; i++) {
            poolToggle.click();
        }
    }
    public void clickAssociationEmergencyLink(){
        associationEmergencyLink.click();
        for (WebElement toggle : emergencyToggles) {
            for (int i = 0; i < 2; i++) {
                toggle.click(); // click to open and close
            }
        }
    }
    public void clickSearchBox(){
        searchBox.click();
        searchBox.sendKeys("Pool");

    }
}
