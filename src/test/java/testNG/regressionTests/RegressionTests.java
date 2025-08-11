package testNG.regressionTests;
import org.testng.annotations.Test;
import pasgFactory.homePageLinks.FindAllLinks;
import pasgFactory.homeTabs.aboutTab.AboutTab;
import pasgFactory.homeTabs.aboutTab.MapLink;
import pasgFactory.homeTabs.aboutTab.NeighborhoodLink;
import pasgFactory.homeTabs.contactTab.ContactsTab;
import pasgFactory.homeTabs.newsTab.NewsTab;
import testNG.testBases.TestBase;


public class RegressionTests extends TestBase {

    @Test
    public void findAllHomePageLinks() {
        FindAllLinks allLinks = new FindAllLinks(driver);
        allLinks.getValidLinks();
        allLinks.checkBrokenLinks();
    }

    @Test
    public void testNewsTab() {

        NewsTab newsTab = new NewsTab(driver);
        newsTab.clickTabNews();
        newsTab.scrollDown();
        newsTab.takeScreenShot("C:\\Users\\Khaled\\OneDrive\\Desktop.png");
    }

    @Test
    public void testContactTab() {
        ContactsTab contactsTab = new ContactsTab(driver);
        contactsTab.clickContactsTab();
        contactsTab.isEmergencyContactsVisible();
    }

    @Test
    public void testAboutTab() {
        AboutTab aboutTab = new AboutTab(driver);
        aboutTab.clickAboutTab();
        aboutTab.clickLinkAndClose("aspen");
        aboutTab.clickLoftLink();
    }

    @Test
    public void testMapLink() throws InterruptedException {
        MapLink mapLink = new MapLink(driver);
        //mapLink.switchToMapIframe();
        mapLink.moveOverAboutTab();
        mapLink.clickMapLink();
        mapLink.clickSatelliteIcon();
        mapLink.clickMapAndSelectDeselectTerrain();
        mapLink.clickZoomInZoomOut();
        mapLink.clickMapCamera();
        mapLink.clickAllCameraArrows();
        mapLink.doubleClickPegmanIcon();
    }

    @Test
    public void testNeighborhoodLink() throws InterruptedException {
        NeighborhoodLink neighborhoodLink = new NeighborhoodLink(driver);
        neighborhoodLink.moveOverAboutTab();
        neighborhoodLink.hoverAndClickNeighborhoodLink();
        neighborhoodLink.clickAndCloseAllLinks();
    }
}