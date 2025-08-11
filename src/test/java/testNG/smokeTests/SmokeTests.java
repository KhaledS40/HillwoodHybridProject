package testNG.smokeTests;
import org.testng.annotations.Test;
import pasgFactory.homePageLinks.HomePageLinks;
import pasgFactory.homeTabs.faqsTab.FAQsTab;
import testNG.testBases.TestBase;
import java.io.IOException;


public class SmokeTests extends TestBase {

    @Test
    public void testHomeTab() throws IOException {

        HomePageLinks homeTab = new HomePageLinks(driver);
        homeTab.verifyPageTitle();
        homeTab.verifyCondoTitle();
        homeTab.clickAboutTab();
        homeTab.clickNewsTab();
        homeTab.clickFAQsTab();
        homeTab.clickLInksTab();
        homeTab.clickContactTab();
    }

    @Test
    public void testFAQsTab() throws InterruptedException {
        FAQsTab faQs = new FAQsTab(driver);
        faQs.clickFAQsTab();
        faQs.toggleAllFaqDropdowns();
    }
}
