package testNG.aboutTabLinks;
import org.testng.annotations.Test;
import pasgFactory.homeTabs.aboutTab.NeighborhoodLink;
import testNG.testBases.TestBase;


public class NeighborhoodLnk extends TestBase {

    NeighborhoodLink neighborhoodLink;

    @Test
    public void testNeighborhoodLink() throws InterruptedException {
        neighborhoodLink = new NeighborhoodLink(driver);
        neighborhoodLink.moveOverAboutTab();
        neighborhoodLink.hoverAndClickNeighborhoodLink();
        neighborhoodLink.clickAndCloseAllLinks();
    }
}
