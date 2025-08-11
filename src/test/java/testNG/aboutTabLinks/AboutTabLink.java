package testNG.aboutTabLinks;
import org.testng.annotations.Test;
import pasgFactory.homeTabs.aboutTab.AboutTab;
import testNG.testBases.TestBase;


public class AboutTabLink extends TestBase {

    AboutTab aboutTab;

    @Test
    public void testAboutTab(){
        aboutTab = new AboutTab(driver);
        aboutTab.clickAboutTab();
        aboutTab.clickLinkAndClose("aspen");
        aboutTab.clickLoftLink();
    }
}
