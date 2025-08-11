package stepDefinitions.faqTab;
import io.cucumber.java.en.*;
import pasgFactory.homeTabs.faqsTab.FAQsTab;
import testComponenets.BaseClass;
import testComponenets.Utilities;
import static testComponenets.BaseClass.driver;


public class FAQsSteps {

    FAQsTab FAQ;
    @Given("user is clicking on FAQs tab")
    public void user_is_clicking_on_fa_qs_tab() {
        FAQ = new FAQsTab(driver);
        FAQ.clickFAQsTab();
    }
    @When("user clicks on How Dos toggles")
    public void user_clicks_on_how_dos_toggles() throws InterruptedException {
        FAQ.toggleAllFaqDropdowns();
    }
    @Then("user verify the page by capturing screenshot")
    public void user_verify_the_page_by_capturing_screenshot() {
        String screenshotPath = "C:\\Users\\Khaled\\OneDrive\\Documents\\screenshot.png";
        Utilities.takeScreenShot(BaseClass.driver, screenshotPath);
    }
}
