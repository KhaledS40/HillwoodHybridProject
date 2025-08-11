package stepDefinitions.aboutTab;
import io.cucumber.java.en.*;
import pasgFactory.homeTabs.aboutTab.NeighborhoodLink;
import static testComponenets.BaseClass.driver;


public class NeighborhoodLinkSteps {

    NeighborhoodLink neighborhood;
    @Given("user hovers to {string}")
    public void user_hovers_to(String tabName) throws InterruptedException {
        neighborhood = new NeighborhoodLink(driver);

        if (tabName.equalsIgnoreCase("AboutTab")){
            neighborhood.moveOverAboutTab();
        }
    }
    @When("user hovers to {string} and click")
    public void user_hovers_to_and_click(String neighborhoodLink) {
        if (neighborhoodLink.equalsIgnoreCase("NeighborhoodLink")){
            neighborhood.hoverAndClickNeighborhoodLink();
        }
    }
    @Then("user should be able to click all links on the page")
    public void user_should_be_able_to_click_all_links_on_the_page() throws InterruptedException {
        neighborhood.clickAndCloseAllLinks();
    }
}
