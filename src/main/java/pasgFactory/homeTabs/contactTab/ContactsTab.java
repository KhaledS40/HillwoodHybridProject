package pasgFactory.homeTabs.contactTab;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class ContactsTab {

    public WebDriver driver;
    public ContactsTab(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "comp-ii8ja49g5")
    WebElement contactsTab;

    @FindBy(xpath = "//h2[normalize-space()='Emergency Contacts']")
    WebElement emergencyContact;

    public void clickContactsTab(){
        contactsTab.click();
    }
    public boolean isEmergencyContactsVisible(){
        return emergencyContact.isDisplayed();
    }
}
