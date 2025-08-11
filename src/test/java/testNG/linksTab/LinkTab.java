package testNG.linksTab;
import org.testng.annotations.Test;
import pasgFactory.homeTabs.linksTab.LinksTab;
import testNG.testBases.TestBase;


public class LinkTab extends TestBase {

    LinksTab linksTab;

    @Test
    public void testLinksTab(){
        linksTab = new LinksTab(driver);
        linksTab.clickLinksTab();
        linksTab.clickAllLinks();
    }
}
