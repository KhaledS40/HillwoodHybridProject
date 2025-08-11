package stepDefinitions.newsTab;
import io.cucumber.java.en.*;
import pasgFactory.homeTabs.newsTab.NewsTab;

import static testComponenets.BaseClass.driver;


public class NewsSteps {

    NewsTab news;
    @Given("user is able to clicking news tab")
    public void user_clicks_news_tab_on_the_homepage(){
        news = new NewsTab(driver);
        news.clickTabNews();
    }
    @When("user scrolls down the page")
    public void user_scrolls_down_the_page() {

        news.scrollDown();
    }

    @Then("user can take screenshot")
    public void user_can_take_screenshot() {
        news.takeScreenShot("C:\\Users\\Khaled");
    }
}