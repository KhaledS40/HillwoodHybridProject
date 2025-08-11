package stepDefinitions.contactsTab;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pasgFactory.homeTabs.contactTab.ContactsTab;
import testComponenets.BaseClass;
import testComponenets.Utilities;
import static testComponenets.BaseClass.driver;



public class ContactsTabSteps {

    ContactsTab contact;
    @Given("user wants to click {string} link")
    public void user_wants_to_click_link(String linkName) {
        contact = new ContactsTab(driver);
        if (linkName.equalsIgnoreCase("Contacts")) {
            contact.clickContactsTab();
        }
    }
    @When("user verify {string} text")
    public void user_verify_text(String expectedText) {
        String screenshotPath = "C:\\Users\\Khaled\\OneDrive\\Documents\\screenshot.png";
        Utilities.takeScreenShot(BaseClass.driver, screenshotPath);


    }
    @Then("user will be able to take a screenshot")
    public void user_will_be_able_to_take_a_screenshot() {
        Assert.assertTrue("Emergency Contacts text not visible!", contact.isEmergencyContactsVisible());
    }
}
