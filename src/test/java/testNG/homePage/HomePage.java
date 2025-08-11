package testNG.homePage;
import org.testng.annotations.Test;
import pasgFactory.homePageLinks.HomePageLinks;
import testNG.testBases.TestBase;

import java.io.IOException;


public class HomePage extends TestBase {

    HomePageLinks homeTab ;

    @Test
    public void testHomeTab() throws IOException {
        //TestBase.initializeDriver();
        homeTab = new HomePageLinks(driver);
        homeTab.verifyPageTitle();
        homeTab.verifyCondoTitle();
        homeTab.clickAboutTab();
        homeTab.clickNewsTab();
        homeTab.clickFAQsTab();
        homeTab.clickLInksTab();
        homeTab.clickContactTab();
    }
}
