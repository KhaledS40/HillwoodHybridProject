package stepDefinitions;
import pasgFactory.homePageLinks.HomePageLinks;
import testComponenets.BaseClass;
import io.cucumber.java.en.*;
import java.io.IOException;
import static testComponenets.BaseClass.driver;


public class HomePageLinksSteps {

    HomePageLinks home;
    BaseClass base ;
    @Given("user is on the homepage")
    public void user_is_on_the_homepage() throws IOException {
        base = new BaseClass();
        base.initializeDriver();
        //home = new HomePageLinks(driver);

    }
    @When("user verify homeTitle and subTitle")
    public void user_verify_homeTitle(){
        home = new HomePageLinks(driver);
        home.verifyPageTitle();
        home.verifyCondoTitle();
    }
    @When("user clicks on AboutTab")
    public void user_clicks_on_about_tab() {
        home.clickAboutTab();
    }
    @And("user clicks on NewsTab")
    public void user_clicks_on_news_tab() {
        home.clickNewsTab();
    }
    @And("user clicks on FAQsTab")
    public void user_clicks_on_fa_qs_tab() {
        home.clickFAQsTab();
    }
    @And("user clicks LinksTab")
    public void user_clicks_links_tab() {
        home.clickLInksTab();
    }
    @And("user clicks on ContactsTab")
    public void user_clicks_on_contacts_tab() {
        home.clickContactTab();
    }
    @And("user clicks on HomeTab")
    public void user_clicks_on_home_tab() {
        home.clickHomeTab();
    }
    @Then("user should be able to click facebook link")
    public void user_should_be_able_to_click_facebook_link() {
        home.clickFaceBookLink();
    }
    @And("user verify HillWood Mark on the bottom of the page")
    public void user_verify_hillWood_mark_on_the_bottom_of_the_page() {
        home.clickVerifyHillWoodMark();
    }
    @And("user now close the browser")
    public void user_now_close_the_browser() {
        base.tearDown();
    }
}
