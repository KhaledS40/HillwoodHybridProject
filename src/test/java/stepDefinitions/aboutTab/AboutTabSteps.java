package stepDefinitions.aboutTab;
import io.cucumber.java.en.*;
import pasgFactory.homeTabs.aboutTab.AboutTab;
import static testComponenets.BaseClass.driver;


public class AboutTabSteps {

    AboutTab aboutTab;
    @Given("And user clicks on AboutTab")
    public void and_user_clicks_on_about_tab() {
        aboutTab = new AboutTab(driver);
        aboutTab.clickAboutTab();
    }
    @When("user clicks on {string} link and close it")
    public void user_clicks_on_link_and_close_it(String linkName) {
        aboutTab.clickLinkAndClose(linkName);
    }
    @Then("user can finally clicks on Loft link and close it")
    public void user_can_finally_clicks_on_link_and_close_it() {
        aboutTab.clickLoftLink();

    }
}
