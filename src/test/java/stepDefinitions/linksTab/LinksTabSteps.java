package stepDefinitions.linksTab;
import io.cucumber.java.en.*;
import pasgFactory.homeTabs.linksTab.LinksTab;
import static testComponenets.BaseClass.driver;


public class LinksTabSteps {

    LinksTab links;
    @Given("user wants to click links tab and Links page open")
    public void user_wants_to_click_links_tab_and_links_page_open() {
       links = new LinksTab(driver);
       links.clickLinksTab();
    }
    @When("user clicks {string} link")
    public void user_clicks_link(String linksName) {
        links.clickLinksToOpenAndClose(linksName);
    }
    @Then("user should be now able to click {string} link")
    public void user_should_be_now_able_to_click_link(String linkName) {
        links.clickLinksToOpenAndClose(linkName);
    }
}
